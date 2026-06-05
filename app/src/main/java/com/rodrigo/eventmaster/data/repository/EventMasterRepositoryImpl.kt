package com.rodrigo.eventmaster.data.repository

import com.rodrigo.eventmaster.data.mapper.toDomain
import com.rodrigo.eventmaster.data.remote.EventMasterApiService
import com.rodrigo.eventmaster.data.remote.dto.CreateCategoryRequest
import com.rodrigo.eventmaster.data.remote.dto.CreateEventRequest
import com.rodrigo.eventmaster.model.Category
import com.rodrigo.eventmaster.model.Event
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventMasterRepositoryImpl @Inject constructor(
    private val apiService: EventMasterApiService
) : EventMasterRepository {
    private val categories = MutableStateFlow<List<Category>>(emptyList())
    private val events = MutableStateFlow<List<Event>>(emptyList())

    override fun observeCategories(): Flow<List<Category>> =
        categories.onStart {
            runCatching { refreshCategories() }
        }

    override fun observeEvents(): Flow<List<Event>> =
        events.onStart {
            runCatching { refreshEvents() }
        }

    override fun observeEvent(eventId: Long): Flow<Event?> =
        events
            .onStart { runCatching { refreshEvent(eventId) } }
            .map { eventList -> eventList.firstOrNull { it.id == eventId } }

    override suspend fun seedDefaultCategories() {
        refreshCategories()
        if (categories.value.isEmpty()) {
            listOf("M\u00fasica", "Tecnolog\u00eda", "Deportes").forEach { categoryName ->
                apiService.createCategory(CreateCategoryRequest(categoryName))
            }
            refreshCategories()
        }
    }

    override suspend fun addCategory(name: String) {
        val createdCategory = apiService
            .createCategory(CreateCategoryRequest(name.trim()))
            .toDomain()

        categories.update { current ->
            (current + createdCategory)
                .distinctBy { it.id }
                .sortedBy { it.name.lowercase() }
        }
    }

    override suspend fun addEvent(title: String, description: String, categoryId: Long) {
        val createdEvent = apiService
            .createEvent(
                CreateEventRequest(
                    title = title.trim(),
                    description = description.trim(),
                    categoryId = categoryId
                )
            )
            .toDomain()

        events.update { current ->
            (current + createdEvent)
                .distinctBy { it.id }
                .sortedWith(compareBy<Event> { it.categoryName.lowercase() }.thenBy { it.title.lowercase() })
        }
    }

    private suspend fun refreshCategories() {
        categories.value = apiService
            .getCategories()
            .map { it.toDomain() }
            .sortedBy { it.name.lowercase() }
    }

    private suspend fun refreshEvents() {
        events.value = apiService
            .getEvents()
            .map { it.toDomain() }
            .sortedWith(compareBy<Event> { it.categoryName.lowercase() }.thenBy { it.title.lowercase() })
    }

    private suspend fun refreshEvent(eventId: Long) {
        val remoteEvent = apiService.getEvent(eventId).toDomain()

        events.update { current ->
            (current.filterNot { it.id == remoteEvent.id } + remoteEvent)
                .sortedWith(compareBy<Event> { it.categoryName.lowercase() }.thenBy { it.title.lowercase() })
        }
    }
}

package com.rodrigo.eventmaster.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rodrigo.eventmaster.data.repository.EventMasterRepository
import com.rodrigo.eventmaster.model.Event
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class EventViewModel @Inject constructor(
    private val repository: EventMasterRepository
) : ViewModel() {

    val events: StateFlow<List<Event>> = repository.observeEvents().stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    fun addEvent(
        title: String,
        description: String,
        categoryId: Long,
        onSuccess: () -> Unit = {},
        onError: (Throwable) -> Unit = {}
    ) {
        viewModelScope.launch {
            runCatching {
                repository.addEvent(title, description, categoryId)
            }.onSuccess {
                onSuccess()
            }.onFailure { error ->
                onError(error)
            }
        }
    }
}

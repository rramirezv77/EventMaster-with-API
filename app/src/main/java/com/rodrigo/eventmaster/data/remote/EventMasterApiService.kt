package com.rodrigo.eventmaster.data.remote

import com.rodrigo.eventmaster.data.remote.dto.CategoryDto
import com.rodrigo.eventmaster.data.remote.dto.CreateCategoryRequest
import com.rodrigo.eventmaster.data.remote.dto.CreateEventRequest
import com.rodrigo.eventmaster.data.remote.dto.EventDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface EventMasterApiService {
    @GET("categories")
    suspend fun getCategories(): List<CategoryDto>

    @POST("categories")
    suspend fun createCategory(@Body request: CreateCategoryRequest): CategoryDto

    @GET("events")
    suspend fun getEvents(): List<EventDto>

    @GET("events/{id}")
    suspend fun getEvent(@Path("id") eventId: Long): EventDto

    @POST("events")
    suspend fun createEvent(@Body request: CreateEventRequest): EventDto
}

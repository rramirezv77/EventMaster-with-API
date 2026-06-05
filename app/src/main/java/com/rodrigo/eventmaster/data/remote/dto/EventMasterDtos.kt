package com.rodrigo.eventmaster.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CategoryDto(
    @SerializedName("id") val id: Long,
    @SerializedName("name") val name: String
)

data class EventDto(
    @SerializedName("id") val id: Long,
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("category_id") val categoryId: Long,
    @SerializedName("category_name") val categoryName: String?
)

data class CreateCategoryRequest(
    @SerializedName("name") val name: String
)

data class CreateEventRequest(
    @SerializedName("title") val title: String,
    @SerializedName("description") val description: String,
    @SerializedName("category_id") val categoryId: Long
)

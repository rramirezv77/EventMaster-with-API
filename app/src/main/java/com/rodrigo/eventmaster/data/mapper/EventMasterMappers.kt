package com.rodrigo.eventmaster.data.mapper

import com.rodrigo.eventmaster.data.remote.dto.CategoryDto
import com.rodrigo.eventmaster.data.remote.dto.EventDto
import com.rodrigo.eventmaster.model.Category
import com.rodrigo.eventmaster.model.Event

fun CategoryDto.toDomain() = Category(
    id = id,
    name = name
)

fun EventDto.toDomain() = Event(
    id = id,
    title = title,
    description = description,
    categoryId = categoryId,
    categoryName = categoryName.orEmpty().ifBlank { "Sin categoria" }
)

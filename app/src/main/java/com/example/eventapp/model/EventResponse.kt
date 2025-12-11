package com.example.eventapp.model

data class EventResponse(
    val status: Int,
    val message: String,
    val data: List<Event>
)

package com.example.eventapp

data class EventRequest(
    val title: String,
    val date: String,
    val time: String,
    val location: String,
    val status: String
)

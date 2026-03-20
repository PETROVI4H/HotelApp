package com.hotel.app.data.model

data class BusSchedule(
    val routeNumber: String,
    val destination: String,
    val departureTimes: List<String>,
    val intervalMinutes: Int
)

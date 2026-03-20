package com.hotel.app.data.model

data class MapMarkerItem(
    val id: Int,
    val title: String,
    val description: String,
    val latitude: Double,
    val longitude: Double,
    val type: MarkerType
)

enum class MarkerType {
    PARKING,
    TAXI,
    BUS_STOP,
    RESTAURANT
}

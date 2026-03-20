package com.hotel.app.data.repository

import com.hotel.app.data.model.MapMarkerItem
import com.hotel.app.data.model.MarkerType

object MapRepository {

    fun getMarkers(): List<MapMarkerItem> {
        return listOf(
            MapMarkerItem(
                id = 1,
                title = "Парковка А",
                description = "Бесплатная парковка для гостей отеля",
                latitude = 55.7558,
                longitude = 37.6173,
                type = MarkerType.PARKING
            ),
            MapMarkerItem(
                id = 2,
                title = "Парковка Б",
                description = "Подземная — 200₽/час",
                latitude = 55.7563,
                longitude = 37.6185,
                type = MarkerType.PARKING
            ),
            MapMarkerItem(
                id = 3,
                title = "Стоянка такси",
                description = "Официальная стоянка такси отеля",
                latitude = 55.7550,
                longitude = 37.6160,
                type = MarkerType.TAXI
            ),
            MapMarkerItem(
                id = 4,
                title = "Трансфер в аэропорт",
                description = "Заказ у стойки reception",
                latitude = 55.7548,
                longitude = 37.6155,
                type = MarkerType.TAXI
            ),
            MapMarkerItem(
                id = 5,
                title = "Остановка автобуса",
                description = "Маршруты: 15, 23, 47А",
                latitude = 55.7565,
                longitude = 37.6195,
                type = MarkerType.BUS_STOP
            ),
            MapMarkerItem(
                id = 6,
                title = "Ресторан «Берёзка»",
                description = "Русская кухня, 5 мин пешком",
                latitude = 55.7545,
                longitude = 37.6150,
                type = MarkerType.RESTAURANT
            ),
            MapMarkerItem(
                id = 7,
                title = "Кафе «Уют»",
                description = "Завтраки и обеды, 3 мин пешком",
                latitude = 55.7570,
                longitude = 37.6200,
                type = MarkerType.RESTAURANT
            )
        )
    }
}

package com.hotel.app.data.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class HotelService(
    val id: Int,
    val name: String,
    val description: String,
    val price: Int,
    val serviceType: String
) : Parcelable

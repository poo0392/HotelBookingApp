package com.example.hotelbookingapp.data

import androidx.annotation.StringRes

data class RoomDetails(
    @StringRes val hotelName:Int,
    val roomType:String,
    val roomPrice: Int
)

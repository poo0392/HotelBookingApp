package com.example.hotelbookingapp.data

import androidx.annotation.StringRes
import com.example.hotelbookingapp.R

object DataSource {

    fun loadHotelItems(): List<Hotels> {
        return listOf(
            Hotels(R.string.hotel_valentines, R.drawable.hotel_valentines, "Goa"),
            Hotels(R.string.hotel_byke, R.drawable.hotel_byke, "Goa"),
            Hotels(R.string.hotel_mayflower, R.drawable.hotel_mayflower, "Goa"),
            Hotels(R.string.hotel_aurelia, R.drawable.hotel_aurelia, "Goa"),
            Hotels(R.string.hotel_ginger, R.drawable.hotel_ginger, "Goa"),
        )
    }

    fun loadRoomDetails(
        @StringRes hotelName:Int
    ): List<RoomDetails> {
        return listOf(
            RoomDetails(R.string.hotel_valentines, "Deluxe Room", 5000),
            RoomDetails(R.string.hotel_valentines, "Deluxe Suite", 8000),
            RoomDetails(R.string.hotel_byke, "Deluxe Room", 7000),
            RoomDetails(R.string.hotel_byke, "Deluxe Suite", 9000),
        ).filter {
            it.hotelName == hotelName
        }
    }
}
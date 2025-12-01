package com.example.hotelbookingapp.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Hotels(
    @StringRes val hotelNameId : Int,
    @DrawableRes val imageResourceId:Int,
    val location: String
)

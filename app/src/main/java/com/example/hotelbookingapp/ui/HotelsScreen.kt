package com.example.hotelbookingapp.ui

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hotelbookingapp.data.DataSource
import com.example.hotelbookingapp.data.Hotels
import java.text.NumberFormat
import java.util.Locale


@Composable
fun HotelsScreen() {


    LazyColumn(
        modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(DataSource.loadHotelItems()){
            HotelCard(it)
        }

    }
}

@Composable
fun HotelCard(
    hotels : Hotels
    ){
    val context = LocalContext.current
    val hotelName = stringResource(hotels.hotelNameId)
    val hotelRooms = DataSource.loadRoomDetails(hotels.hotelNameId)

    val prices = hotelRooms.map { it.roomPrice }
    val minPrice = prices.minOrNull() ?: 0
    val maxPrice = prices.maxOrNull() ?: 0

    Card(
        modifier = Modifier.fillMaxWidth()
            .clickable{
                Toast.makeText(context,"$hotelName was Selected",Toast.LENGTH_SHORT).show()
            }
    ){
        Column {
            Image(
                painter = painterResource(hotels.imageResourceId),
                modifier = Modifier.fillMaxWidth()
                    .height(180.dp),
                contentScale = ContentScale.Crop,
                contentDescription = hotels.hotelNameId.toString()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Text(
                    text =  hotelName + ", ${hotels.location}",
                    fontSize = 18.sp,
                    color = Color.DarkGray,
                    modifier = Modifier
                        .padding(10.dp),
                    fontWeight = FontWeight.Bold
                )

                if (hotelRooms.isEmpty()) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(224, 102, 102, 255)
                        ),
                        shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 8.dp)

                    ) {
                        Text(
                            text = "Sold Out",
                            fontSize = 14.sp,
                            color = Color.White,
                            maxLines = 1,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                } else {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = Color(74, 142, 192, 255)
                        ),
                        shape = RoundedCornerShape(topStart = 0.dp, topEnd = 0.dp, bottomStart = 8.dp)

                    )
                    {
                        Text(
                            text = "Rs.${NumberFormat.getNumberInstance(Locale.US).format(minPrice)} to Rs.${NumberFormat.getNumberInstance(Locale.US).format(maxPrice)}",
                            fontSize = 14.sp,
                            color = Color.White,
                            maxLines = 1,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }
            }
        }

    }
}
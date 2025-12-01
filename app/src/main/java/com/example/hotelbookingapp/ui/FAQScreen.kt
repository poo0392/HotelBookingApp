package com.example.hotelbookingapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hotelbookingapp.R

@Composable
fun FAQScreen(){
    Column(modifier = Modifier.padding(16.dp)
    ) {
        Image(modifier = Modifier.fillMaxWidth(),
            painter = painterResource(R.drawable.faq),
            contentDescription = "FAQ",
            alignment = Alignment.Center
        )

        Text(
            text = "1. What happens if I enter the wrong OTP " +
                    "during account verification?",
            modifier = Modifier.padding(0.dp,10.dp),
            fontSize = 18.sp,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "If you enter the wrong OTP, " +
                    "you will be shown an error message and will " +
                    "have to re-enter the correct code. " +
                    "Please mention the correct OTP that you receive " +
                    "on your registered mobile number via SMS to proceed " +
                    "with the verification process successfully.",
            modifier =  Modifier.fillMaxWidth(),
            fontSize = 15.sp,
            color = Color.Gray,
            textAlign = TextAlign.Justify
        )
        Text(
            text = "2. Where can I contact if I face any issues while " +
                    "booking a hotel room using the app?",
            modifier = Modifier.padding(0.dp,10.dp),
            fontSize = 18.sp,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "If you face any issues during your booking process you can " +
                    "reach out to our customer support team by " +
                    "at dummy@book_nest.com or call us at 9999999999.",
            modifier = Modifier.fillMaxWidth(),
            fontSize = 15.sp,
            color = Color.Gray,
            textAlign = TextAlign.Justify
        )
        Text(
            text = "3. Is my personal information secure when using this app?",
            modifier = Modifier.padding(0.dp,10.dp),
            fontSize = 18.sp,
            color = Color.Blue,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Yes, we value the trust of our users and prioritise " +
                    "the security of their personal information. All your data, " +
                    "including personal details and booking information is secure with us " +
                    "and protected using encryption protocols to ensure confidentiality.",
            modifier =  Modifier.fillMaxWidth(),
            fontSize = 15.sp,
            color = Color.Gray,
            textAlign = TextAlign.Justify
        )
    }
}
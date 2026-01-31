package com.example.myapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PaymentScreen(
    course: Course,
    theme: AppTheme,
    onPaymentSuccess: () -> Unit,
    onBackClick: () -> Unit
) {
    val cardHolder = remember { mutableStateOf("") }
    val cardNumber = remember { mutableStateOf("") }
    val cvv = remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.backgroundColor)
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        // শিরোনাম
        Text(
            text = "💳 Payment",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = theme.textColor
        )

        Spacer(modifier = Modifier.height(24.dp))

        // কোর্স সারমর্ম
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(theme.cardBackgroundColor, RoundedCornerShape(12.dp))
                .padding(16.dp)
        ) {
            Text(
                text = "Course Summary",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = theme.textColor
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = course.name,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = theme.textColor
            )
            Text(
                text = course.description,
                fontSize = 12.sp,
                color = theme.secondaryTextColor,
                modifier = Modifier.padding(top = 8.dp)
            )
            Text(
                text = course.price,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF00AA00),
                modifier = Modifier.padding(top = 12.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // পেমেন্ট ফর্ম
        Text(
            text = "🏧 Card Details",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = theme.textColor
        )

        Spacer(modifier = Modifier.height(16.dp))

        // কার্ডহোল্ডার নাম
        TextField(
            value = cardHolder.value,
            onValueChange = { cardHolder.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            placeholder = { Text("Cardholder Name") },
            label = { Text("Name") },
            singleLine = true
        )

        // কার্ড নম্বর
        TextField(
            value = cardNumber.value,
            onValueChange = { cardNumber.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp),
            placeholder = { Text("1234 5678 9012 3456") },
            label = { Text("Card Number") },
            singleLine = true
        )

        // CVV
        TextField(
            value = cvv.value,
            onValueChange = { cvv.value = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 32.dp),
            placeholder = { Text("123") },
            label = { Text("CVV") },
            singleLine = true
        )

        // পে বাটন - বড় এবং সবুজ
        Button(
            onClick = onPaymentSuccess,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF00AA00)
            )
        ) {
            Text(
                text = "Pay Now - ${course.price}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ক্যান্সেল বাটন - বড় এবং লাল
        Button(
            onClick = onBackClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFB6134A)
            )
        ) {
            Text(
                text = "Cancel",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}


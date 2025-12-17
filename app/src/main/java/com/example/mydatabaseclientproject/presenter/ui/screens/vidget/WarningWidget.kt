package com.example.mydatabaseclientproject.presenter.ui.screens.vidget

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WarningWidget(
    title: String,
    message: String
){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(100.dp)
            .background(color = Color.LightGray, shape = RoundedCornerShape(16.dp))
            .height(200.dp)
    ){
        //title
        Text(
            text = title,
            modifier = Modifier
                .fillMaxWidth()
                .height(45.dp)
                .offset(0.dp, 12.dp)
                .padding(10.dp),
            fontSize = 20.sp,
            textAlign = TextAlign.Center
        )
        //content
        Text(
            text = message,
            modifier = Modifier
                .fillMaxWidth()
                .height(145.dp)
                .align(Alignment.Center),
            fontSize = 17.sp
        )
        Box(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .padding(16.dp)
                .height(60.dp)
                .align(Alignment.BottomStart)
                .background(color = Color.Gray, shape = RoundedCornerShape(16.dp))
        ){

        }
        Box(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .padding(16.dp)
                .height(60.dp)
                .align(Alignment.BottomEnd)
                .background(color = Color.Gray, shape = RoundedCornerShape(16.dp))
        ){

        }

    }
}
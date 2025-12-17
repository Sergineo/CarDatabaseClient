package com.example.mydatabaseclientproject.presenter.ui.screens.second_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mydatabaseclientproject.data.local.room.model.Car

@Composable
fun SecondScreen(
    listCars: List<Car>
){
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.DarkGray)
    ){
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(710.dp)
                .padding(start = 10.dp, end = 10.dp)
                .background(
                    color = Color(0x50000000),
                    shape = RoundedCornerShape(40.dp)
                )
                .align(Alignment.Center)
        ){
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Color.Gray,
                            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                        )
                        .padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    TableCell(text = "Марка/Модель", weight = 0.3f, isHeader = true)
                    TableCell(text = "Год", weight = 0.15f, isHeader = true)
                    TableCell(text = "Класс", weight = 0.15f, isHeader = true)
                    TableCell(text = "Мощн.", weight = 0.15f, isHeader = true)
                    TableCell(text = "Гос. №", weight = 0.25f, isHeader = true)
                }
                if (listCars.isEmpty()) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "Список пуст", color = Color.Black)
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(listCars) { car ->
                            CarRow(car)
                            Divider(color = Color.LightGray)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun CarRow(car: Car) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val markModel = "${car.carMark ?: ""} ${car.carModel ?: ""}".trim().ifEmpty { "-" }

        TableCell(text = markModel, weight = 0.3f)
        TableCell(text = car.fabricRelease ?: "-", weight = 0.15f)
        TableCell(text = car.carClass ?: "-", weight = 0.15f)
        TableCell(text = car.carPower?.toString() ?: "-", weight = 0.15f)
        TableCell(text = car.registerNumber ?: "-", weight = 0.25f)
    }
}

@Composable
fun RowScope.TableCell(
    text: String,
    weight: Float,
    isHeader: Boolean = false
) {
    Text(
        text = text,
        modifier = Modifier.weight(weight),
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        fontSize = if (isHeader) 12.sp else 14.sp,
        fontWeight = if (isHeader) FontWeight.Bold else FontWeight.Normal,
        color = if (isHeader) Color.White else Color.LightGray
    )
}
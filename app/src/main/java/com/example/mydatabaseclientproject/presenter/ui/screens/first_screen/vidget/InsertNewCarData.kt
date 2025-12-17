package com.example.mydatabaseclientproject.presenter.ui.screens.first_screen.vidget

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mydatabaseclientproject.data.local.room.model.Car
import com.example.mydatabaseclientproject.presenter.ui.modifiers.fastClickable
import com.example.mydatabaseclientproject.presenter.ui.utils.validateField

@Composable
fun InsertNewCarData(
    visible: Boolean,
    onDeleteInsertCarWidget: () -> Unit,
    onInsertNewCar: (car: Car) -> Unit,
){
    val context = LocalContext.current

    var carMark by remember { mutableStateOf("") }
    var carModel by remember { mutableStateOf("") }
    var fabricRelease by remember {mutableStateOf("") }
    var carClass by remember { mutableStateOf("") }
    var carPower by remember { mutableStateOf("") }
    var registerNumber by remember { mutableStateOf("") }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(200)),
        exit = fadeOut(tween(200)),
        modifier = Modifier
            .offset(0.dp, 110.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(610.dp)
                .padding(start = 24.dp, end = 24.dp)
                .background(
                    color = Color(0x50000000),
                    shape = RoundedCornerShape(16.dp)
                )
        ){
            Text(
                text = "Добавление автомобиля",
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(0.dp, 24.dp),
                color = Color.White,
                textAlign = TextAlign.Center
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 60.dp)
                    .background(
                        color = Color.DarkGray,
                        shape = RoundedCornerShape(16.dp)
                    )
            ){
                OutlinedTextField(
                    value = carMark,
                    onValueChange = { carMark = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 15.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите марку авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)
                    )
                )
                OutlinedTextField(
                    value = carModel,
                    onValueChange = { carModel = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 85.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите модель авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)
                    )
                )
                OutlinedTextField(
                    value = fabricRelease,
                    onValueChange = { fabricRelease = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 155.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите год выпуска авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)
                    )
                )
                OutlinedTextField(
                    value = carClass,
                    onValueChange = { carClass = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 225.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите класс авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)
                    )
                )
                OutlinedTextField(
                    value = carPower,
                    onValueChange = { carPower = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 295.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите мощность авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)

                    )
                )
                OutlinedTextField(
                    value = registerNumber,
                    onValueChange = { registerNumber = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 365.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите гос.номер авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE)
                    )
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .fillMaxWidth()
                        .height(70.dp)
                        .padding(bottom = 10.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(1f)
                            .padding(6.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .fastClickable {
                                onDeleteInsertCarWidget()
                            }
                            .clip(RoundedCornerShape(16.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    color = Color(0x50000000),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = Color.White,
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                textAlign = TextAlign.Center,
                                color = Color.White,
                                text = "Отмена"
                            )
                        }
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .weight(0.8f)
                            .padding(6.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .fastClickable {
                                if (
                                    validateField(carMark) &&
                                    validateField(carModel) &&
                                    validateField(fabricRelease) &&
//                                    validateFabricReleaseCar(fabricRelease) &&
                                    validateField(carClass) &&
//                                    validateClassCar(carClass) &&
                                    validateField(carPower) &&
//                                    validatePowerCar(carPower) &&
                                    validateField(registerNumber)
//                                    validateRegisterNumber(registerNumber)
                                ) {
                                    val car = Car(
                                        id = null,
                                        carMark = carMark,
                                        carModel = carModel,
                                        fabricRelease = fabricRelease,
                                        carClass = carClass,
                                        carPower = carPower.toInt(),
                                        registerNumber = registerNumber
                                    )
                                    onInsertNewCar(car)
                                    onDeleteInsertCarWidget()
                                } else {
                                    Toast.makeText(context, "Ошибка при вводе данных, попробуйте еще раз", Toast.LENGTH_SHORT)
                                        .show()
                                }
                            }
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    color = Color(0xFF80A4AE),
                                    shape = RoundedCornerShape(16.dp)
                                )
                                .border(
                                    width = 1.dp,
                                    color = Color.White,
                                    shape = RoundedCornerShape(16.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                textAlign = TextAlign.Center,
                                color = Color.White,
                                text = "Добавить"
                            )
                        }
                    }
                }
            }
        }
    }
}
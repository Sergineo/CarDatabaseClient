package com.example.mydatabaseclientproject.presenter.ui.screens.first_screen.vidget

import android.content.Context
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.mydatabaseclientproject.presenter.ui.modifiers.fastClickable
import com.example.mydatabaseclientproject.presenter.ui.utils.validateField
import com.example.mydatabaseclientproject.presenter.ui.utils.validateRegisterNumber

@Composable
fun DeleteCarData(
    visible: Boolean,
    onDeleteWidgetExit: () -> Unit,
    onDeleteCar: (registerNumber: String, context: Context) -> Unit
){
    val context = LocalContext.current

    var registerNumber by remember { mutableStateOf("") }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(200)),
        exit = fadeOut(tween(200)),
        modifier = Modifier
            .offset(0.dp, 200.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
                .padding(24.dp)
                .shadow(
                    elevation = 12.dp,
                    ambientColor = Color.DarkGray,
                    spotColor = Color.Black,
                    clip = false
                )
                .background(
                    color = Color(0x50000000),
                    shape = RoundedCornerShape(8)
                )
                .clip(RoundedCornerShape(16.dp))
        ) {
            Text(
                text = "Удаление автомобиля",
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
                    .background(color = Color.DarkGray, shape = RoundedCornerShape(16.dp))
            ) {
                OutlinedTextField(
                    value = registerNumber,
                    onValueChange = { registerNumber = it },
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .offset(0.dp, 15.dp)
                        .padding(12.dp),
                    label = { Text(text = "Введите гос.номер авто..") },
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedBorderColor = Color.White,
                        unfocusedContainerColor = Color(0xFF80A4AE),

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
                                onDeleteWidgetExit()
                            }
                            .clip(RoundedCornerShape(16.dp))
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
                            .fastClickable{
                                if(
                                    validateField(registerNumber)
//                                    validateRegisterNumber(registerNumber)
                                ){
                                    onDeleteCar(registerNumber, context)
                                }else{
                                    Toast.makeText(context, "Неправильный регистрационный номер", Toast.LENGTH_SHORT)
                                        .show()
                                }
                            }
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
                                text = "Удалить"
                            )
                        }
                    }
                }
            }
        }
    }
}
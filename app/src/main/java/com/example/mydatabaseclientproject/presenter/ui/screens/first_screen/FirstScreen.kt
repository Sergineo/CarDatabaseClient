package com.example.mydatabaseclientproject.presenter.ui.screens.first_screen

import android.R.attr.text
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.Indication
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.InteractionSource
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mydatabaseclientproject.presenter.ui.modifiers.fastClickable
import com.example.resortweather.R

@Composable
fun FirstScreen(
    onChangeVisibleState: () -> Unit,
    onChangeInsertVisibleState: () -> Unit
) {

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
            Text(
                text = "Изменения автомобилей",
                color = Color.Gray,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.dp)
                    .offset(0.dp, 40.dp)
                    .padding(start = 40.dp, end = 40.dp)
                    .alpha(0.7f),
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
                    .offset(0.dp, 80.dp)
                    .height(250.dp)
                    .align(Alignment.TopStart)
                    .fastClickable {
                        onChangeInsertVisibleState()
                    }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(
                            elevation = 12.dp,
                            ambientColor = Color.DarkGray,
                            spotColor = Color.Black
                        )
                        .background(color = Color.DarkGray, shape = RoundedCornerShape(20.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.car),
                        contentDescription = null,
                        tint = Color(0xFF80A4AE),
                        modifier = Modifier
                            .size(100.dp, 100.dp)
                            .align(Alignment.CenterStart)
                            .offset(35.dp, 0.dp)
                    )
                    Text(
                        text = "Добавить автомобиль",
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset(145.dp),
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(15.dp)
                    .offset(0.dp, -80.dp)
                    .height(250.dp)
                    .align(Alignment.BottomStart)
                    .fastClickable {
                        onChangeVisibleState()
                    }
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .shadow(
                            elevation = 12.dp,
                            ambientColor = Color.DarkGray,
                            spotColor = Color.Black
                        )
                        .background(color = Color.DarkGray, shape = RoundedCornerShape(20.dp))
                ) {
                    Icon(
                        painter = painterResource(R.drawable.no_car),
                        contentDescription = null,
                        tint = Color(0xFF80A4AE),
                        modifier = Modifier
                            .size(100.dp, 100.dp)
                            .align(Alignment.CenterStart)
                            .offset(35.dp, 0.dp)
                    )
                    Text(
                        text = "Удалить автомобиль",
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .offset(145.dp),
                        fontSize = 16.sp,
                        color = Color.White
                    )
                }
            }
        }
    }
}
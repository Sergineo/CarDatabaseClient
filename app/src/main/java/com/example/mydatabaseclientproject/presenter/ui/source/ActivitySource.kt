package com.example.mydatabaseclientproject.presenter.ui.source

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.mydatabaseclientproject.presenter.ui.modifiers.clickableBottomBar
import com.example.mydatabaseclientproject.presenter.ui.nav.NavRoot
import com.example.mydatabaseclientproject.presenter.ui.nav.OneScreen
import com.example.mydatabaseclientproject.presenter.ui.nav.TwoScreen
import com.example.resortweather.R

class ActivitySource : AppCompatActivity(){
    override fun onCreate(bundle: Bundle?) {
        super.onCreate(bundle)
        setContent {
            val navController: NavHostController = rememberNavController()
            Scaffold(
                topBar = {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 34.dp)
                            .height(50.dp)
                            .background(color = Color(0x50000000))
                            .offset(0.dp, 12.dp),
                        contentAlignment = Alignment.Center
                    ){
                        Text(
                            text = "Автомобильный учёт",
                            modifier = Modifier.fillMaxSize(),
                            color = Color.White,
                            fontSize = 22.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                },
                containerColor = Color.DarkGray,
                bottomBar = {
                    BottomAppBar(
                        containerColor = Color(0x50000000),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(80.dp)
                            .padding(bottom = 14.dp, start = 12.dp, end = 12.dp)
                            .shadow(
                                elevation = 12.dp,
                                shape = RoundedCornerShape(40.dp),
                                clip = true
                            )
                            .clip(shape = RoundedCornerShape(40.dp))
                    ) {
                        IconButton(
                            onClick = {navController.navigate(OneScreen)},
                            modifier = Modifier
                                .weight(1f)
                                .height(70.dp)
                                .clickableBottomBar{}
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.change),
                                contentDescription = "Редактирование",
                                tint = Color(color = 0xFF80A4AE),
                                modifier = Modifier
                                    .zIndex(1f)
                                    .size(30.dp, 30.dp)
                                    .offset(0.dp, (-6).dp)
                                    .alpha(1f)
                            )
                            Text(
                                text = "Редактирование",
                                color = Color.White,
                                fontSize = 9.sp,
                                modifier = Modifier.offset(0.dp, 16.dp)
                            )
                        }
                        IconButton(
                            onClick = { navController.navigate(TwoScreen) },
                            modifier = Modifier
                                .weight(1f)
                                .height(70.dp)
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.list),
                                contentDescription = "Список авто",
                                tint = Color(color = 0xFF80A4AE),
                                modifier = Modifier
                                    .zIndex(1f)
                                    .size(30.dp, 30.dp)
                                    .offset(0.dp, (-6).dp)
                                    .alpha(1f)
                            )
                            Text(
                                text = "Список авто",
                                color = Color.White,
                                fontSize = 9.sp,
                                modifier = Modifier.offset(0.dp, 16.dp)
                            )
                        }
                    }
                }
            ) { innerPadding ->
                NavRoot(
                    modifier = Modifier.padding(innerPadding),
                    navController = navController
                )
            }
        }
    }
}
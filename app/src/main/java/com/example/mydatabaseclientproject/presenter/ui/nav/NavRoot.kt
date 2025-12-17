package com.example.mydatabaseclientproject.presenter.ui.nav

import androidx.compose.animation.core.tween
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOut
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.mydatabaseclientproject.data.local.room.model.Car
import com.example.mydatabaseclientproject.presenter.ui.screens.first_screen.FirstScreen
import com.example.mydatabaseclientproject.presenter.ui.screens.first_screen.vidget.DeleteCarData
import com.example.mydatabaseclientproject.presenter.ui.screens.first_screen.vidget.InsertNewCarData
import com.example.mydatabaseclientproject.presenter.ui.screens.second_screen.SecondScreen
import com.example.mydatabaseclientproject.presenter.view_model.CarViewModel
import kotlinx.coroutines.flow.compose
import org.koin.androidx.compose.koinViewModel

@Composable
fun NavRoot(
    modifier: Modifier,
    navController: NavHostController,
    vm: CarViewModel = koinViewModel(),
){
    NavHost(navController = navController, startDestination = OneScreen){
        vm.loadAllCars()

        composable<OneScreen>(
            enterTransition = {slideInHorizontally(initialOffsetX = { -it }, animationSpec = tween(300))},
            exitTransition =  {slideOutHorizontally(targetOffsetX = { -it }, animationSpec = tween(300))}
        ) {
            FirstScreen(
                onChangeVisibleState = {
                    vm.changeVisibleState(true)
                },
                onChangeInsertVisibleState = {
                    vm.changeInsertVisibleState(true)
                }
            )
            DeleteCarData(
                visible = vm._widgetVisibleState.collectAsState().value,
                onDeleteWidgetExit = {
                    vm.changeVisibleState(false)
                },
                onDeleteCar = {registerNumber, context ->
                    vm.deleteCar(registerNumber, context)
                }
            )
            InsertNewCarData(
                visible = vm._insertWidgetVisibleState.collectAsState().value,
                onDeleteInsertCarWidget = {
                    vm.changeInsertVisibleState(false)
                },
                onInsertNewCar = {car ->
                    vm.pasteNewCar(car)
                }
            )
        }
        composable<TwoScreen>(
            enterTransition = {slideInHorizontally(initialOffsetX = { it }, animationSpec = tween(300))},
            exitTransition =  {slideOutHorizontally(targetOffsetX = { it }, animationSpec = tween(300))}
        ) {
            SecondScreen(
                listCars = vm._carListState.collectAsState().value
            )
        }
    }
}
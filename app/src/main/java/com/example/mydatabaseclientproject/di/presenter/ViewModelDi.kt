package com.example.mydatabaseclientproject.di.presenter

import androidx.navigation.NavHostController
import com.example.mydatabaseclientproject.data.local.room.model.Car
import com.example.mydatabaseclientproject.presenter.view_model.CarViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val viewModelDi = module {
    viewModel{CarViewModel()}
    single{ (navController: NavHostController) -> navController }
    factory {get<Car>()}
}

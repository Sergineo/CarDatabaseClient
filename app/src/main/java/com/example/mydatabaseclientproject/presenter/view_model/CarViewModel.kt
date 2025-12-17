package com.example.mydatabaseclientproject.presenter.view_model

import android.content.Context
import android.widget.Toast
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mydatabaseclientproject.data.local.room.data_source.CarSource
import com.example.mydatabaseclientproject.data.local.room.model.Car
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class CarViewModel: ViewModel(), KoinComponent {
    val carSource: CarSource by inject()

    val _carListState = MutableStateFlow<List<Car>>(emptyList())
    val carListState: StateFlow<List<Car>> = _carListState.asStateFlow()

    fun loadAllCars() {
        viewModelScope.launch {
            _carListState.update { carListState -> carSource.getAllCarData() }
        }
    }

    fun pasteNewCar(car: Car) {
        viewModelScope.launch {
            _carListState.update { carListState -> carListState + car }
            carSource.loadCar(car = car)
        }
    }

    fun deleteCar(registerNumber: String, context: Context) {
        viewModelScope.launch {
            val carList = _carListState.value.toMutableList()
            val deletableCar = carList.find{it.registerNumber == registerNumber}
            if (deletableCar != null){
                carList.remove(deletableCar)
                _carListState.update { carListState -> carList }
                changeVisibleState(false)
                carSource.deleteCar(registerNumber = registerNumber)
            }else{
                Toast.makeText(context, "Такого автомобиля не существует", Toast.LENGTH_SHORT).show()
            }
        }
    }

    val _widgetVisibleState = MutableStateFlow<Boolean>(false)
    val widgetVisibleState: StateFlow<Boolean> = _widgetVisibleState.asStateFlow()

    fun changeVisibleState(st: Boolean){
        _widgetVisibleState.update{widgetVisibleState -> st}
    }

    val _insertWidgetVisibleState = MutableStateFlow<Boolean>(false)
    val insertWidgetVisibleState: StateFlow<Boolean> = _insertWidgetVisibleState.asStateFlow()

    fun changeInsertVisibleState(st: Boolean){
        _insertWidgetVisibleState.update{insertWidgetVisibleState -> st}
    }
}
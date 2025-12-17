package com.example.mydatabaseclientproject.data.local.room.data_source

import com.example.mydatabaseclientproject.data.local.room.dao.CarDao
import com.example.mydatabaseclientproject.data.local.room.model.Car
import org.koin.core.component.KoinComponent
import org.koin.core.component.inject

class CarSource : KoinComponent {
    val carDao: CarDao by inject()

    suspend fun getAllCarData(): List<Car> {
        return carDao.getAllCars()
    }

    suspend fun loadCar(car: Car){
        carDao.setNewCar(car = car)
    }

    suspend fun deleteCar(registerNumber: String){
        carDao.deleteCar(registerNumber = registerNumber)
    }
}
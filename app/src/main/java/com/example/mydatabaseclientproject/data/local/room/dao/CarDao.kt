package com.example.mydatabaseclientproject.data.local.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.example.mydatabaseclientproject.data.local.room.model.Car

@Dao
interface CarDao {
    @Insert
    suspend fun setNewCar(car: Car)

    @Query("SELECT * FROM car")
    suspend fun getAllCars(): List<Car>

    @Query("DELETE FROM car WHERE register_number = :registerNumber")
    suspend fun deleteCar(registerNumber: String)
}
package com.example.mydatabaseclientproject.data.local.room.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
@Entity(tableName = "car")
data class Car(
    @PrimaryKey(autoGenerate = true)
    val id: Long? = null,
    @ColumnInfo(name = "car_mark")
    val carMark: String? = "",
    @ColumnInfo(name = "car_model")
    val carModel: String? = "",
    @ColumnInfo(name = "fabric_release")
    val fabricRelease: String? = "",
    @ColumnInfo(name = "car_class")
    val carClass: String? = "",
    @ColumnInfo(name = "car_power")
    val carPower: Int? = null,
    @ColumnInfo(name = "register_number")
    val registerNumber: String? = ""
)

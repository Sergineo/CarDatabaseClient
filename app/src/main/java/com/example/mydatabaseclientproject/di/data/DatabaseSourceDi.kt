package com.example.mydatabaseclientproject.di.data

import com.example.mydatabaseclientproject.data.local.room.config.AppDatabase
import com.example.mydatabaseclientproject.data.local.room.dao.CarDao
import com.example.mydatabaseclientproject.data.local.room.data_source.CarSource
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val databaseSourceDi = module {
    single{
        AppDatabase.getDatabase(androidApplication()).carDao()
    }
    single {
        CarSource()
    }
}
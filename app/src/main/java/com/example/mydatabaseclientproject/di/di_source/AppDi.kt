package com.example.mydatabaseclientproject.di.di_source

import android.app.Application
import com.example.mydatabaseclientproject.di.data.databaseSourceDi
import com.example.mydatabaseclientproject.di.presenter.viewModelDi
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class AppDi : Application(){
    override fun onCreate(){
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@AppDi)
            modules(listOf(databaseSourceDi, viewModelDi))
        }
    }
}
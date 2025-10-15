package com.example.ms3

import android.app.Application
import androidx.room.Room
import dagger.hilt.android.HiltAndroidApp

//@HiltAndroidApp
class App: Application() {

    lateinit var db1: AppDatabase

    override fun onCreate() {
        super.onCreate()

        db1 = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "db1"
        ).fallbackToDestructiveMigration().build()
    }
}
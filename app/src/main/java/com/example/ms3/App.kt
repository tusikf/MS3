package com.example.ms3

import android.app.Application
import androidx.room.Room
import dagger.hilt.android.HiltAndroidApp

//@HiltAndroidApp
class App: Application() {

    lateinit var db: AppDatabase

    override fun onCreate() {
        super.onCreate()

        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "db"
        ).fallbackToDestructiveMigration().build()
    }
}
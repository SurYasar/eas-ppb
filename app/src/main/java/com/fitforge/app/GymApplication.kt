package com.fitforge.app

import android.app.Application
import com.fitforge.app.data.database.AppDatabase

class GymApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    override fun onCreate() {
        super.onCreate()
    }
}

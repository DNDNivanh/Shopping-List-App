package com.cartlab.app

import android.app.Application
import com.cartlab.app.data.database.AppDatabase

class CartLabApplication : Application() {

    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    override fun onCreate() {
        super.onCreate()
    }
}

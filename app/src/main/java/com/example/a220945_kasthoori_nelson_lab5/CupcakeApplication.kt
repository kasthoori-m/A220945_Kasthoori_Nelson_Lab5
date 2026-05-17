package com.example.a220945_kasthoori_nelson_lab5

import android.app.Application

class CupcakeApplication : Application() {

    // We use "lazy" so the database and repository are only created when they are actually needed
    val database: OrderDatabase by lazy { OrderDatabase.getDatabase(this) }

    val repository: OrderRepository by lazy { OrderRepository(database.orderDao()) }
}
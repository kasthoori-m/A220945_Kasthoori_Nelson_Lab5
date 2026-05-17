package com.example.a220945_kasthoori_nelson_lab5

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

// This annotation requires OrderEntity to be recognized.
// Once the package matches, the "const val" error disappears!
@Database(entities = [OrderEntity::class], version = 1, exportSchema = false)
abstract class OrderDatabase : RoomDatabase() {

    // Connects the database to your DAO
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var Instance: OrderDatabase? = null

        fun getDatabase(context: Context): OrderDatabase {
            // if the Instance is not null, return it, otherwise create a new database instance.
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    OrderDatabase::class.java,
                    "order_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
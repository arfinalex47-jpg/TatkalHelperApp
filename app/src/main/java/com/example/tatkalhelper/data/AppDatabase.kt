package com.example.tatkalhelper.data

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import android.content.Context

@Database(entities = [Passenger::class, Reminder::class], version = 1)
abstract class AppDatabase: RoomDatabase() {
    abstract fun passengerDao(): PassengerDao
    abstract fun reminderDao(): ReminderDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null
        fun get(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            val inst = Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "tatkal_db")
                .fallbackToDestructiveMigration()
                .allowMainThreadQueries() // small demo app; replace with coroutine usage in production
                .build()
            INSTANCE = inst
            inst
        }
    }
}

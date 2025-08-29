package com.example.tatkalhelper

import android.content.Context
import com.example.tatkalhelper.data.AppDatabase
import com.example.tatkalhelper.data.Passenger
import kotlinx.coroutines.*

object SampleDataInitializer {
    fun ensureSampleData(ctx: Context) {
        val db = AppDatabase.get(ctx)
        // Quick check if passengers exist
        val cur = db.query("SELECT COUNT(*) FROM passengers", null)
        var count = 0
        if (cur != null) {
            if (cur.moveToFirst()) count = cur.getInt(0)
            cur.close()
        }
        if (count == 0) {
            // insert demo passenger
            Thread {
                db.passengerDao().insert(Passenger(name = "Rahul Sharma", age = 28, gender = "Male", berthPref = "Lower", idType = "Aadhaar", idNumber = "****1234", mobile = "9876543210"))
            }.start()
        }
    }
}

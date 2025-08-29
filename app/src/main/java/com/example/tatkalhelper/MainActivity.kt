package com.example.tatkalhelper

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.material3.MaterialTheme
import com.example.tatkalhelper.ui.theme.TatkalHelperTheme
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.content.getSystemService

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()
        SampleDataInitializer.ensureSampleData(this)
        setContent {
            TatkalHelperTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    MainNavHost()
                }
            }
        }
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Tatkal Reminders"
            val descriptionText = "Notifications for Tatkal reminders"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel("tatkal_channel", name, importance).apply {
                description = descriptionText
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 300, 150, 300)
            }
            val notificationManager: NotificationManager? = getSystemService()
            notificationManager?.createNotificationChannel(channel)
        }
    }
}

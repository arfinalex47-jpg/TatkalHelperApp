package com.example.tatkalhelper.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.tatkalhelper.data.AppDatabase
import android.app.PendingIntent
import android.app.TaskStackBuilder
import com.example.tatkalhelper.MainActivity

class ReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        val db = AppDatabase.get(context)
        val passengers = db.passengerDao().all() // this is a Flow; for demo we'll get count via DB query directly
        // For simplicity (demo), get count using main thread query
        val list = db.query("SELECT * FROM passengers", null)
        val count = list?.count ?: 0
        val hour = intent?.getIntExtra("hour", -1)
        val minute = intent?.getIntExtra("minute", -1)
        val timeText = if (hour!=null && hour!=-1) String.format("%02d:%02d", hour, minute) else "Reminder"

        val openIntent = Intent(context, MainActivity::class.java)
        val pendingIntent: PendingIntent? = TaskStackBuilder.create(context).run {
            addNextIntentWithParentStack(openIntent)
            getPendingIntent(0, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE)
        }

        val notification = NotificationCompat.Builder(context, "tatkal_channel")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("Tatkal Reminder")
            .setContentText("$timeText – $count passengers saved. Open IRCTC now!")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setDefaults(NotificationCompat.DEFAULT_ALL) // sound + vibration
            .build()

        with(NotificationManagerCompat.from(context)) {
            notify((System.currentTimeMillis()%Integer.MAX_VALUE).toInt(), notification)
        }
    }
}

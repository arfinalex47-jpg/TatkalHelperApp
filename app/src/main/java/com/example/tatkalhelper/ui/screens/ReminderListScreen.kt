package com.example.tatkalhelper.ui.screens

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tatkalhelper.data.AppDatabase
import com.example.tatkalhelper.data.Reminder
import com.example.tatkalhelper.alarm.ReminderReceiver
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.util.*

@Composable
fun ReminderListScreen(nav: NavController) {
    val ctx = nav.context
    val db = AppDatabase.get(ctx)
    val dao = db.reminderDao()
    val remindersState = produceState<List<Reminder>>(initialValue = emptyList(), key1 = Unit) {
        dao.all().collectLatest { value = it }
    }
    val scope = rememberCoroutineScope()
    var showPicker by remember { mutableStateOf(false) }
    if (showPicker) {
        TimePickerDialog(onDismiss = { showPicker = false }, onTimeSelected = { h, m ->
            scope.launch {
                val id = dao.insert(Reminder(hour = h, minute = m))
                scheduleAlarm(ctx, id.toInt(), h, m)
            }
            showPicker = false
        })
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Reminders", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { showPicker = true }) { Text("Add Reminder") }
        }
        Spacer(modifier = Modifier.height(12.dp))
        if (remindersState.value.isEmpty()) {
            Text("No reminders. Add one to get system notifications with sound & vibration.")
        } else {
            LazyColumn { items(remindersState.value) { r ->
                Card(modifier = Modifier.fillMaxWidth().padding(6.dp)) {
                    Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(String.format("%02d:%02d", r.hour, r.minute), style = MaterialTheme.typography.titleMedium)
                        Row {
                            Button(onClick = {
                                // delete and cancel alarm
                                scope.launch {
                                    dao.delete(r)
                                    cancelAlarm(ctx, r.id.toInt(), r.hour, r.minute)
                                }
                            }) { Text("Delete") }
                        }
                    }
                }
            } }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { nav.navigate("home") }, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}

fun scheduleAlarm(ctx: Context, alarmId: Int, hour: Int, minute: Int) {
    val alarmManager = ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(ctx, ReminderReceiver::class.java).apply {
        putExtra("alarmId", alarmId)
    }
    val pending = PendingIntent.getBroadcast(ctx, alarmId, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    val cal = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, hour)
        set(Calendar.MINUTE, minute)
        set(Calendar.SECOND, 0)
        if (before(Calendar.getInstance())) add(Calendar.DATE, 1)
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
        alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, cal.timeInMillis, pending)
    } else {
        alarmManager.setExact(AlarmManager.RTC_WAKEUP, cal.timeInMillis, pending)
    }
}

fun cancelAlarm(ctx: Context, alarmId: Int, hour: Int, minute: Int) {
    val alarmManager = ctx.getSystemService(Context.ALARM_SERVICE) as AlarmManager
    val intent = Intent(ctx, ReminderReceiver::class.java)
    val pending = PendingIntent.getBroadcast(ctx, alarmId, intent, PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT)
    alarmManager.cancel(pending)
}

package com.example.tatkalhelper.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import java.util.*
import androidx.compose.ui.platform.LocalContext
import android.app.TimePickerDialog as AndroidTimePicker

@Composable
fun TimePickerDialog(onDismiss: () -> Unit, onTimeSelected: (Int, Int) -> Unit) {
    val ctx = LocalContext.current
    var show by remember { mutableStateOf(true) }
    if (!show) return
    DisposableEffect(Unit) {
        val now = Calendar.getInstance()
        val dp = AndroidTimePicker(ctx, { _, h, m ->
            onTimeSelected(h, m)
        }, now.get(Calendar.HOUR_OF_DAY), now.get(Calendar.MINUTE), false)
        dp.setOnCancelListener { onDismiss() }
        dp.show()
        onDispose { show = false }
    }
}

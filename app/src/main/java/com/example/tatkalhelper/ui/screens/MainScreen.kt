package com.example.tatkalhelper.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import android.content.Intent
import android.net.Uri
import android.content.Context
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch

@Composable
fun MainScreen(nav: NavController) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Tatkal Helper", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { nav.navigate("passengers") }, modifier = Modifier.fillMaxWidth()) {
            Text("Manage Passengers")
        }
        Spacer(modifier = Modifier.height(12.dp))
        Button(onClick = { nav.navigate("reminders") }, modifier = Modifier.fillMaxWidth()) {
            Text("Reminders & Countdown")
        }
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = {
            // Open IRCTC app or website
            openIrctc(nav.context)
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Open IRCTC App / Site")
        }
    }
}

private fun openIrctc(ctx: Context) {
    try {
        val pkg = "com.irctc.connect"
        val intent = ctx.packageManager.getLaunchIntentForPackage(pkg)
        if (intent != null) {
            ctx.startActivity(intent)
        } else {
            val browser = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.irctc.co.in"))
            browser.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            ctx.startActivity(browser)
        }
    } catch (e: Exception) {
        e.printStackTrace()
    }
}

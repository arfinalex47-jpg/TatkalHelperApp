package com.example.tatkalhelper.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.tatkalhelper.data.AppDatabase
import com.example.tatkalhelper.data.Passenger
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

@Composable
fun PassengerListScreen(nav: NavController) {
    val ctx = nav.context
    val db = AppDatabase.get(ctx)
    val dao = db.passengerDao()
    val list = produceState<List<Passenger>>(initialValue = emptyList(), key1 = Unit) {
        dao.all().collectLatest { value = it }
    }
    val scope = rememberCoroutineScope()
    var showAdd by remember { mutableStateOf(false) }
    if (showAdd) {
        AddPassengerDialog(onDismiss = { showAdd = false }, onSave = { p ->
            scope.launch { dao.insert(p) }
            showAdd = false
        })
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Passengers", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { showAdd = true }) { Text("Add") }
        }
        Spacer(modifier = Modifier.height(14.dp))
        if (list.value.isEmpty()) {
            Text("No passengers yet. Demo data added on first run.") 
        } else {
            LazyColumn { items(list.value) { p ->
                Card(modifier = Modifier.fillMaxWidth().padding(6.dp)) {
                    Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                        Column {
                            Text(p.name, style = MaterialTheme.typography.titleMedium)
                            Text("${p.age} • ${p.gender} • ${p.berthPref ?: "-"}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            } }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { nav.navigate("home") }, modifier = Modifier.fillMaxWidth()) { Text("Back") }
    }
}

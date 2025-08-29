package com.example.tatkalhelper.ui.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.*
import androidx.compose.ui.unit.dp
import com.example.tatkalhelper.data.Passenger

@Composable
fun AddPassengerDialog(onDismiss: () -> Unit, onSave: (Passenger) -> Unit) {
    var name by remember { mutableStateOf("") }
    var age by remember { mutableStateOf(25) }
    var gender by remember { mutableStateOf("Male") }
    var berth by remember { mutableStateOf("") }
    var idType by remember { mutableStateOf("Aadhaar") }
    var idNumber by remember { mutableStateOf("****1234") }
    var mobile by remember { mutableStateOf("") }

    AlertDialog(onDismissRequest = onDismiss, confirmButton = {
        Button(onClick = {
            onSave(Passenger(name = name, age = age, gender = gender, berthPref = berth, idType = idType, idNumber = idNumber, mobile = mobile))
        }) { Text("Save") }
    }, dismissButton = {
        TextButton(onClick = onDismiss) { Text("Cancel") }
    }, title = { Text("Add Passenger") }, text = {
        Column {
            OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = age.toString(), onValueChange = { age = it.toIntOrNull()?:25 }, label = { Text("Age") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = gender, onValueChange = { gender = it }, label = { Text("Gender") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = berth, onValueChange = { berth = it }, label = { Text("Berth Preference") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = idNumber, onValueChange = { idNumber = it }, label = { Text("ID Number (last 4 shown)") }, modifier = Modifier.fillMaxWidth())
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(value = mobile, onValueChange = { mobile = it }, label = { Text("Mobile") }, modifier = Modifier.fillMaxWidth())
        }
    })
}

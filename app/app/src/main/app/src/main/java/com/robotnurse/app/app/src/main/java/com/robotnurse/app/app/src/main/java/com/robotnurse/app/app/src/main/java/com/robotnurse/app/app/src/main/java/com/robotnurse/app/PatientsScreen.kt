package com.robotnurse.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Patient(
    val name: String,
    val room: String,
    val department: String,
    val status: String
)

@Composable
fun PatientsScreen() {
    var search by remember { mutableStateOf("") }

    val patients = listOf(
        Patient("بیمار نمونه ۱", "اتاق ۱۰۱", "داخلی", "دارو آماده است"),
        Patient("بیمار نمونه ۲", "اتاق ۲۰۲", "جراحی", "در انتظار دارو"),
        Patient("بیمار نمونه ۳", "اتاق ۳۰۱", "مراقبت ویژه", "در حال بررسی")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("مدیریت بیماران", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("جستجوی بیمار یا اتاق") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            items(patients.filter {
                it.name.contains(search, ignoreCase = true) ||
                it.room.contains(search, ignoreCase = true)
            }) { patient ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(patient.name, style = MaterialTheme.typography.titleMedium)
                        Text("اتاق: ${patient.room}")
                        Text("بخش: ${patient.department}")
                        Text("وضعیت: ${patient.status}")
                    }
                }
            }
        }
    }
}

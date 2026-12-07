package com.robotnurse.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Medicine(
    val name: String,
    val patient: String,
    val room: String,
    val status: String
)

@Composable
fun MedicinesScreen() {
    var search by remember { mutableStateOf("") }

    val medicines = listOf(
        Medicine("داروی نمونه ۱", "بیمار نمونه ۱", "۱۰۱", "آماده ارسال"),
        Medicine("داروی نمونه ۲", "بیمار نمونه ۲", "۲۰۲", "در انتظار تأیید"),
        Medicine("داروی نمونه ۳", "بیمار نمونه ۳", "۳۰۱", "تحویل نمایشی")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "مدیریت داروها",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = search,
            onValueChange = { search = it },
            label = { Text("جستجوی دارو یا بیمار") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(medicines.filter {
                it.name.contains(search, true) ||
                it.patient.contains(search, true)
            }) { medicine ->

                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            medicine.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("بیمار: ${medicine.patient}")
                        Text("اتاق: ${medicine.room}")
                        Text("وضعیت: ${medicine.status}")
                    }
                }
            }
        }
    }
}

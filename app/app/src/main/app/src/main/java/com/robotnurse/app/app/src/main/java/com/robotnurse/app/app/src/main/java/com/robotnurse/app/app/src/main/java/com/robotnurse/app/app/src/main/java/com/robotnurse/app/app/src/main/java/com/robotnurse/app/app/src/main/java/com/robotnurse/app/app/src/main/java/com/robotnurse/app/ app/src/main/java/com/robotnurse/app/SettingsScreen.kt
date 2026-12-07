
package com.robotnurse.app

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() {
    var hospitalName by remember {
        mutableStateOf("بیمارستان نمونه")
    }

    var robotName by remember {
        mutableStateOf("Robot Nurse")
    }

    var notifications by remember {
        mutableStateOf(true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "تنظیمات سیستم",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = hospitalName,
            onValueChange = { hospitalName = it },
            label = { Text("نام بیمارستان") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = robotName,
            onValueChange = { robotName = it },
            label = { Text("نام ربات") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("اعلان‌های سیستم")
                Switch(
                    checked = notifications,
                    onCheckedChange = {
                        notifications = it
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text("نسخه برنامه: 1.0")
        Text("وضعیت: نسخه آزمایشی")
        Text("نام پروژه: Robot Nurse")
    }
}

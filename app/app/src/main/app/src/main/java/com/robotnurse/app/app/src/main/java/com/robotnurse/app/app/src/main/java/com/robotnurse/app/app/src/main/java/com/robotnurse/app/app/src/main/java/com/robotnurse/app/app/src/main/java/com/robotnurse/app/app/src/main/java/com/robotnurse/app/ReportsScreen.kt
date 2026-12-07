package com.robotnurse.app

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class RobotReport(
    val title: String,
    val time: String,
    val description: String
)

@Composable
fun ReportsScreen() {

    val reports = listOf(
        RobotReport(
            "شروع به کار ربات",
            "08:00",
            "ربات آماده فعالیت شد."
        ),
        RobotReport(
            "حرکت به بخش داخلی",
            "08:15",
            "ماموریت نمایشی ثبت شد."
        ),
        RobotReport(
            "پایان مأموریت",
            "08:30",
            "ربات به ایستگاه بازگشت."
        ),
        RobotReport(
            "بررسی وضعیت",
            "08:45",
            "وضعیت نمایشی سیستم بررسی شد."
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            "گزارش‌ها و سوابق",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("تعداد مأموریت‌های نمونه")
                Text(
                    "۱۲",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            "آخرین فعالیت‌ها",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(reports) { report ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            report.title,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Text("زمان: ${report.time}")
                        Text(report.description)
                    }
                }
            }
        }
    }
}

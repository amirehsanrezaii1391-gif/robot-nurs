
package com.robotnurse.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.robotnurse.app.ui.theme.RobotNurseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RobotNurseTheme {
                RobotNurseNavigation()
            }
        }
    }
}

@Composable
fun RobotNurseNavigation() {
    var selectedPage by remember { mutableStateOf("خانه") }

    Scaffold(
        bottomBar = {
            NavigationBar {
                listOf(
                    "خانه",
                    "ربات",
                    "بیماران",
                    "داروها",
                    "گزارش‌ها"
                ).forEach { page ->
                    NavigationBarItem(
                        selected = selectedPage == page,
                        onClick = { selectedPage = page },
                        icon = {},
                        label = { Text(page) }
                    )
                }
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            when (selectedPage) {
                "خانه" -> DashboardScreen(
                    nurseName = "پرستار نمونه",
                    department = "بخش عمومی",
                    onRobotClick = { selectedPage = "ربات" },
                    onPatientsClick = { selectedPage = "بیماران" },
                    onMedicinesClick = { selectedPage = "داروها" },
                    onReportsClick = { selectedPage = "گزارش‌ها" }
                )

                "ربات" -> RobotControlScreen()
                "بیماران" -> PatientsScreen()
                "داروها" -> MedicinesScreen()
                "گزارش‌ها" -> ReportsScreen()
            }
        }
    }
}
</Composable>


package com.robotnurse.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RobotNurseApp()
        }
    }
}

private val Blue = Color(0xFF1769AA)
private val Background = Color(0xFFF2F6FA)

@Composable
fun RobotNurseApp() {
    var selected by remember { mutableStateOf("داشبورد") }

    MaterialTheme {
        Scaffold(
            containerColor = Background,
            topBar = {
                Surface(color = Blue) {
                    Column(Modifier.padding(20.dp)) {
                        Text(
                            "ROBOT NURSE",
                            color = Color.White,
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "سامانه هوشمند مدیریت ربات پرستار",
                            color = Color.White
                        )
                    }
                }
            },
            bottomBar = {
                NavigationBar {
                    listOf("داشبورد", "ربات", "بیماران", "تنظیمات")
                        .forEach { item ->
                            NavigationBarItem(
                                selected = selected == item,
                                onClick = { selected = item },
                                icon = {},
                                label = { Text(item) }
                            )
                        }
                }
            }
        ) { padding ->
            Column(
                Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    "سلام، به Robot Nurse خوش آمدید",
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(Modifier.padding(18.dp)) {
                        Text("وضعیت سامانه", color = Blue)
                        Spacer(Modifier.height(8.dp))
                        Text(
                            "آماده راه‌اندازی",
                            fontSize = 23.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text("ارتباط با ربات هنوز برقرار نشده است")
                    }
                }

                Text(
                    "مدیریت بیمارستان",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )

                listOf(
                    "کنترل ربات پرستار",
                    "مدیریت بیماران",
                    "مدیریت داروها",
                    "گزارش مأموریت‌ها"
                ).forEach { title ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(
                            containerColor = Color.White
                        )
                    ) {
                        Row(
                            Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                title,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(Modifier.weight(1f))
                            Text("›", color = Blue, fontSize = 24.sp)
                        }
                    }
                }
            }
        }
    }
}

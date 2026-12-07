
package com.robotnurse.app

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

@Composable
fun RobotControlScreen(
    onBack: () -> Unit
) {
    var robotStatus by remember {
        mutableStateOf("آماده به کار")
    }

    var speed by remember {
        mutableFloatStateOf(50f)
    }

    val blue = Color(0xFF1769AA)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F6FA))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("بازگشت")
            }
            Text(
                "کنترل ربات",
                fontSize = 23.sp,
                fontWeight = FontWeight.Bold,
                color = blue
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(Modifier.padding(20.dp)) {
                Text("وضعیت اتصال")
                Text(
                    "اتصال برقرار نشده",
                    color = Color(0xFFD97706),
                    fontWeight = FontWeight.Bold,
                    fontSize = 19.sp
                )
                Text("این نسخه هنوز به سخت‌افزار متصل نیست.")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                Modifier.padding(18.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "فرمان‌های حرکتی آزمایشی",
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(15.dp))

                Button(onClick = {
                    robotStatus = "فرمان حرکت به جلو ثبت شد"
                }) {
                    Text("↑ حرکت جلو")
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Button(onClick = {
                        robotStatus = "فرمان گردش چپ ثبت شد"
                    }) {
                        Text("← چپ")
                    }

                    Button(onClick = {
                        robotStatus = "فرمان گردش راست ثبت شد"
                    }) {
                        Text("راست →")
                    }
                }

                OutlinedButton(onClick = {
                    robotStatus = "فرمان توقف ثبت شد"
                }) {
                    Text("■ توقف")
                }
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("تنظیم سرعت")
                Slider(
                    value = speed,
                    onValueChange = { speed = it },
                    valueRange = 0f..100f
                )
                Text("مقدار آزمایشی: ${speed.toInt()}٪")
            }
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(Modifier.padding(18.dp)) {
                Text("آخرین فرمان")
                Text(
                    robotStatus,
                    color = blue,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


package com.robotnurse.app

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DashboardScreen(
    nurseName: String,
    department: String,
    onOpenRobot: () -> Unit,
    onOpenPatients: () -> Unit,
    onOpenMedicines: () -> Unit,
    onOpenReports: () -> Unit
) {
    val blue = Color(0xFF1769AA)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F6FA))
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            "داشبورد بیمارستان",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = blue
        )

        Card(
            colors = CardDefaults.cardColors(
                containerColor = blue
            ),
            shape = RoundedCornerShape(20.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(Modifier.padding(20.dp)) {
                Text(
                    "خوش آمدید، $nurseName",
                    color = Color.White,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    "بخش شما: $department",
                    color = Color.White
                )
                Text(
                    "سامانه مدیریت ربات پرستار",
                    color = Color.White
                )
            }
        }

        Text(
            "مرکز کنترل",
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        DashboardCard(
            "کنترل ربات",
            "مدیریت حرکت و وضعیت ربات",
            onOpenRobot
        )

        DashboardCard(
            "مدیریت بیماران",
            "مشاهده و مدیریت اطلاعات بیماران",
            onOpenPatients
        )

        DashboardCard(
            "مدیریت داروها",
            "بررسی سفارش‌ها و محفظه دارو",
            onOpenMedicines
        )

        DashboardCard(
            "گزارش مأموریت‌ها",
            "تاریخچه و گزارش عملکرد",
            onOpenReports
        )
    }
}

@Composable
fun DashboardCard(
    title: String,
    description: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                title,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1769AA)
            )
            Spacer(Modifier.height(5.dp))
            Text(
                description,
                fontSize = 13.sp,
                color = Color.Gray
            )
        }
    }
}

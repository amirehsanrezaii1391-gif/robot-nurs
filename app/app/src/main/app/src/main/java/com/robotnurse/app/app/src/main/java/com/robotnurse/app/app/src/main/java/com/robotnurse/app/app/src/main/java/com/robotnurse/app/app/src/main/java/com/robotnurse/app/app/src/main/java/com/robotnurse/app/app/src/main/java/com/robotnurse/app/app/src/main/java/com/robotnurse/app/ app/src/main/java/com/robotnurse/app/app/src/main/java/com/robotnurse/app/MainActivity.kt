
@Composable
fun RobotNurseNavigation() {
    var selectedPage by remember { mutableStateOf("خانه") }

    val pages = listOf(
        "خانه", "ربات", "بیماران",
        "داروها", "گزارش‌ها", "تنظیمات"
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                pages.forEach { page ->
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
                "تنظیمات" -> SettingsScreen()
            }
        }
    }
}

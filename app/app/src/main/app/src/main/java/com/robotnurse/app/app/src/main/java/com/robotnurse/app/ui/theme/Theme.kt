
package com.robotnurse.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val HospitalBlue = Color(0xFF1769AA)
private val HospitalWhite = Color(0xFFF4F8FC)
private val HospitalGreen = Color(0xFF159B78)

private val HospitalColors = lightColorScheme(
    primary = HospitalBlue,
    secondary = HospitalGreen,
    background = HospitalWhite,
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White
)

@Composable
fun RobotNurseTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = HospitalColors,
        content = content
    )
}


package com.robotnurse.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.robotnurse.app.ui.theme.RobotNurseTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            RobotNurseTheme {
                RobotNurseApp()
            }
        }
    }
}

package com.example.trust_motor_app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.trust_motor_app.navigation.NavGraph
import com.example.trust_motor_app.ui.theme.TrustMotorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrustMotorTheme {
                val navController = rememberNavController()
                NavGraph(navController = navController)
            }
        }
    }
}
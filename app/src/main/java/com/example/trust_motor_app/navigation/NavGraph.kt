package com.example.trust_motor_app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.trust_motor_app.ui.screens.*

object Routes {
    const val SPLASH    = "splash"
    const val SIGNIN    = "signin"
    const val REGISTER  = "register"
    const val HOME      = "home"
    const val DETAIL    = "detail"
    const val BOOKING   = "booking"
    const val PROFILE   = "profile"
    const val MYBOOKING = "mybookings"
}

@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH)    { SplashScreen(navController) }
        composable(Routes.SIGNIN)    { SignInScreen(navController) }
        composable(Routes.REGISTER)  { RegisterScreen(navController) }
        composable(Routes.HOME)      { HomeScreen(navController) }
        composable(Routes.DETAIL)    { DetailScreen(navController) }
        composable(Routes.BOOKING)   { BookingScreen(navController) }
        composable(Routes.PROFILE)   { ProfileScreen(navController) }
        composable(Routes.MYBOOKING) { MyBookingsScreen(navController) }
    }
}
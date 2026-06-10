package com.example.trust_motor_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.trust_motor_app.navigation.Routes
import com.example.trust_motor_app.ui.theme.*

@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyPrimary)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = TextPrimary)
            }
            Text("Profile", color = TextPrimary, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            // Avatar
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(GreenAccent),
                contentAlignment = Alignment.Center
            ) {
                Text("JK", color = NavyPrimary, fontWeight = FontWeight.Bold, fontSize = 28.sp)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text("John Kamau", color = TextPrimary, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            Text("john@example.com", color = TextSecondary, fontSize = 13.sp)

            Spacer(modifier = Modifier.height(6.dp))

            Surface(
                shape = RoundedCornerShape(20.dp),
                color = GreenDim
            ) {
                Text(
                    "Individual Account",
                    color = GreenAccent,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

        // Menu items
        val menuItems = listOf(
            "📋" to "My Bookings",
            "🚗" to "Saved Vehicles",
            "🔔" to "Notifications",
            "⚙️" to "Settings",
            "🚪" to "Sign Out"
        )

        Column(modifier = Modifier.padding(horizontal = 20.dp)) {
            menuItems.forEach { (icon, label) ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp)
                        .clickable {
                            if (label == "My Bookings") navController.navigate(Routes.MYBOOKING)
                            if (label == "Sign Out") navController.navigate(Routes.SIGNIN)
                        },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = NavySurface)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Text(icon, fontSize = 18.sp)
                            Text(label, color = if (label == "Sign Out") MaterialTheme.colorScheme.error else TextPrimary, fontSize = 14.sp)
                        }
                        Text("›", color = TextSecondary, fontSize = 18.sp)
                    }
                }
            }
        }
    }
}


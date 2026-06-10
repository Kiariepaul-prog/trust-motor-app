package com.example.trust_motor_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.trust_motor_app.navigation.Routes
import com.example.trust_motor_app.ui.theme.*

data class Vehicle(
    val name: String,
    val year: Int,
    val mileage: String,
    val location: String,
    val price: String,
    val verified: Boolean
)

val sampleVehicles = listOf(
    Vehicle("Toyota Fielder",  2019, "78,000 km", "Nairobi West",  "KSh 1.2M", true),
    Vehicle("Mazda Demio",     2018, "55,000 km", "Westlands",     "KSh 890K",  false),
    Vehicle("Subaru Forester", 2017, "92,000 km", "Kilimani",      "KSh 1.5M", true),
    Vehicle("Toyota Axio",     2020, "41,000 km", "South B",       "KSh 1.1M", true),
    Vehicle("Honda Fit",       2016, "110,000 km","Eastleigh",     "KSh 650K",  false),
)

@Composable
fun HomeScreen(navController: NavController) {
    var searchQuery by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(NavyPrimary)
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text("Good morning,", color = TextHint, fontSize = 12.sp)
                Text("John K.", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(GreenAccent)
                    .clickable { navController.navigate(Routes.PROFILE) },
                contentAlignment = Alignment.Center
            ) {
                Text("JK", color = NavyPrimary, fontWeight = FontWeight.Bold, fontSize = 14.sp)
            }
            }
        }

        // Search bar
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            placeholder = { Text("Search make, model...", color = TextHint, fontSize = 13.sp) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GreenAccent,
                unfocusedBorderColor = CardBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = GreenAccent
            ),
            shape = RoundedCornerShape(12.dp),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Filter chips
        Row(
            modifier = Modifier.padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("All", "Verified", "Under 1M").forEach { label ->
                val selected = label == "All"
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (selected) GreenAccent else CardSurface,
                    modifier = Modifier.padding(bottom = 4.dp)
                ) {
                    Text(
                        text = label,
                        color = if (selected) NavyPrimary else TextSecondary,
                        fontSize = 12.sp,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Vehicle list
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(sampleVehicles.filter {
                searchQuery.isEmpty() || it.name.contains(searchQuery, ignoreCase = true)
            }) { vehicle ->
                VehicleCard(vehicle = vehicle, onClick = { navController.navigate(Routes.DETAIL) })
            }
        }
    }


@Composable
fun VehicleCard(vehicle: Vehicle, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = NavySurface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column {
                    Text(
                        "${vehicle.name} ${vehicle.year}",
                        color = TextPrimary,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Text(
                        "${vehicle.mileage} · ${vehicle.location}",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                }
                Text(
                    vehicle.price,
                    color = GreenAccent,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }

            if (vehicle.verified) {
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = GreenDim
                ) {
                    Text(
                        "✓  Trust Motor Verified",
                        color = GreenAccent,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

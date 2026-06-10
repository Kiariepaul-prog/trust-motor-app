package com.example.trust_motor_app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.trust_motor_app.ui.theme.*

data class Booking(
    val vehicle: String,
    val date: String,
    val timeSlot: String,
    val location: String,
    val status: String
)

val sampleBookings = listOf(
    Booking("Toyota Fielder 2019",  "12 Jun 2025", "9:00 AM",  "Westlands, Nairobi",  "Confirmed"),
    Booking("Mazda Demio 2018",     "14 Jun 2025", "11:00 AM", "South B, Nairobi",    "Pending"),
    Booking("Subaru Forester 2017", "18 Jun 2025", "2:00 PM",  "Kilimani, Nairobi",   "Pending"),
    Booking("Toyota Axio 2020",     "20 Jun 2025", "9:00 AM",  "Eastleigh, Nairobi",  "Confirmed"),
)

@Composable
fun MyBookingsScreen(navController: NavController) {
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
            Text("My Bookings", color = TextPrimary, fontSize = 17.sp, fontWeight = FontWeight.Bold)
        }

        // Summary row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            listOf(
                "Total" to "${sampleBookings.size}",
                "Confirmed" to "${sampleBookings.count { it.status == "Confirmed" }}",
                "Pending" to "${sampleBookings.count { it.status == "Pending" }}"
            ).forEach { (label, count) ->
                Card(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = NavySurface)
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(count, color = GreenAccent, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                        Text(label, color = TextSecondary, fontSize = 11.sp)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Bookings list
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(sampleBookings) { booking ->
                BookingCard(booking)
            }
        }
    }
}

@Composable
fun BookingCard(booking: Booking) {
    val isConfirmed = booking.status == "Confirmed"

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = NavySurface)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    booking.vehicle,
                    color = TextPrimary,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = RoundedCornerShape(6.dp),
                    color = if (isConfirmed) GreenDim else CardSurface
                ) {
                    Text(
                        booking.status,
                        color = if (isConfirmed) GreenAccent else TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            HorizontalDivider(color = CardBorder, thickness = 0.5.dp)

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("📅  ${booking.date}", color = TextSecondary, fontSize = 12.sp)
                    Text("⏰  ${booking.timeSlot}", color = TextSecondary, fontSize = 12.sp)
                }
                Column(
                    horizontalAlignment = Alignment.End,
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text("📍  ${booking.location}", color = TextSecondary, fontSize = 12.sp)
                }
            }
        }
    }
}
package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@Composable
fun AdminVolunteerDashboardScreen(
    language: AppLanguage,
    requests: List<BloodRequestEntity>,
    donors: List<DonorEntity>,
    volunteerApps: List<VolunteerApplicationEntity>,
    onUpdateRequestStatus: (Int, String) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Default.Dashboard, contentDescription = null, tint = PrimaryRed)
                        Text(
                            text = if (language == AppLanguage.BANGLA) "এডমিন ও ভলান্টিয়ার ড্যাশবোর্ড" else "Admin & Dispatch Control Dashboard",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = PrimaryRed,
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = "${requests.size}", fontSize = 22.sp, fontWeight = FontWeight.Black)
                                Text(text = "Blood Requests", fontSize = 11.sp)
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = SecondaryGreen,
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = "${donors.size}", fontSize = 22.sp, fontWeight = FontWeight.Black)
                                Text(text = "Verified Donors", fontSize = 11.sp)
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.tertiary,
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(text = "${volunteerApps.size}", fontSize = 22.sp, fontWeight = FontWeight.Black)
                                Text(text = "Applications", fontSize = 11.sp)
                            }
                        }
                    }
                }
            }
        }

        item {
            Text(
                text = if (language == AppLanguage.BANGLA) "রক্তের আবেদন ব্যবস্থাপনা (Dispatch Management)" else "Manage Emergency Blood Requests",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }

        items(requests) { req ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "🩸 ${req.bloodGroup} · ${req.patientName}", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = when (req.status) {
                                "COMPLETED" -> SecondaryGreen
                                "MATCHED" -> MaterialTheme.colorScheme.tertiary
                                else -> PrimaryRed
                            },
                            contentColor = Color.White
                        ) {
                            Text(text = req.status, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(text = "🏥 ${req.hospital} (${req.district}) · 📞 ${req.contactNumber}", fontSize = 11.sp)

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onUpdateRequestStatus(req.id, "MATCHED") },
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(vertical = 4.dp)
                        ) {
                            Text("Mark Matched", fontSize = 11.sp)
                        }

                        Button(
                            onClick = { onUpdateRequestStatus(req.id, "COMPLETED") },
                            colors = ButtonDefaults.buttonColors(containerColor = SecondaryGreen),
                            modifier = Modifier.weight(1f),
                            contentPadding = PaddingValues(vertical = 4.dp)
                        ) {
                            Text("Mark Completed", fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

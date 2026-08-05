package com.example.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.*
import com.example.data.local.InitialData
import com.example.ui.language.LanguageManager
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonorDirectoryScreen(
    language: AppLanguage,
    donors: List<DonorEntity>,
    selectedBloodGroup: String?,
    selectedDistrict: String?,
    availableOnly: Boolean,
    onBloodGroupChange: (String?) -> Unit,
    onDistrictChange: (String?) -> Unit,
    onAvailableOnlyChange: (Boolean) -> Unit,
    onRegisterClick: () -> Unit
) {
    val filteredDonors = donors.filter { donor ->
        (selectedBloodGroup == null || donor.bloodGroup == selectedBloodGroup) &&
        (selectedDistrict == null || donor.district.contains(selectedDistrict, ignoreCase = true)) &&
        (!availableOnly || donor.isAvailable)
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onRegisterClick,
                containerColor = SecondaryGreen,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.PersonAdd, contentDescription = null) },
                text = {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "ডোনার নিবন্ধন করুন" else "Become a Donor",
                        fontWeight = FontWeight.Bold
                    )
                },
                modifier = Modifier.testTag("fab_become_donor")
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Header Search & Filters
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = if (language == AppLanguage.BANGLA) "রক্তদাতা ডিরেক্টরি" else "Volunteer Donor Directory",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (language == AppLanguage.BANGLA) "সারাদেশে ${filteredDonors.size} জন রক্তদাতা খুঁজে পাওয়া গেছে" else "Found ${filteredDonors.size} registered donors across Bangladesh",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        FilterChip(
                            selected = availableOnly,
                            onClick = { onAvailableOnlyChange(!availableOnly) },
                            label = {
                                Text(
                                    text = if (language == AppLanguage.BANGLA) "শুধুমাত্র উপলব্ধ" else "Available Only",
                                    fontSize = 11.sp
                                )
                            },
                            leadingIcon = {
                                Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(14.dp))
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Blood Group Filter Chips Row
                    Text(
                        text = if (language == AppLanguage.BANGLA) "রক্তের গ্রুপ নির্বাচন:" else "Blood Group Filter:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedBloodGroup == null,
                                onClick = { onBloodGroupChange(null) },
                                label = { Text(if (language == AppLanguage.BANGLA) "সকল গ্রুপ" else "All Groups") }
                            )
                        }

                        InitialData.BLOOD_GROUPS.forEach { bg ->
                            item {
                                FilterChip(
                                    selected = selectedBloodGroup == bg,
                                    onClick = { onBloodGroupChange(if (selectedBloodGroup == bg) null else bg) },
                                    label = { Text(bg) }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // District Filter Dropdown / Row
                    Text(
                        text = if (language == AppLanguage.BANGLA) "জেলা নির্বাচন:" else "District Filter:",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedDistrict == null,
                                onClick = { onDistrictChange(null) },
                                label = { Text(if (language == AppLanguage.BANGLA) "সব জেলা" else "All Districts") }
                            )
                        }

                        listOf("Dhaka", "Chittagong", "Sylhet", "Rajshahi", "Khulna", "Barisal", "Rangpur", "Mymensingh", "Cumilla", "Bogura").forEach { dist ->
                            item {
                                FilterChip(
                                    selected = selectedDistrict == dist,
                                    onClick = { onDistrictChange(if (selectedDistrict == dist) null else dist) },
                                    label = { Text(dist) }
                                )
                            }
                        }
                    }
                }
            }

            // Donors List
            if (filteredDonors.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.PersonSearch,
                            contentDescription = null,
                            modifier = Modifier.size(48.dp),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (language == AppLanguage.BANGLA) "কোনো রক্তদাতা পাওয়া যায়নি।" else "No blood donors matched your filter criteria.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredDonors) { donor ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = PrimaryRed,
                                            contentColor = Color.White
                                        ) {
                                            Text(
                                                text = donor.bloodGroup,
                                                fontWeight = FontWeight.Black,
                                                fontSize = 18.sp,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }

                                        Column {
                                            Text(
                                                text = donor.name,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 16.sp
                                            )
                                            Text(
                                                text = "🎖️ ${donor.badge}",
                                                fontSize = 11.sp,
                                                color = PrimaryRed,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = if (donor.isAvailable) SecondaryGreen else Color.Gray,
                                        contentColor = Color.White
                                    ) {
                                        Text(
                                            text = if (donor.isAvailable) "AVAILABLE" else "RESTING",
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(text = "📍 District: ${donor.district} ${if (donor.upazila.isNotBlank()) "(${donor.upazila})" else ""}", fontSize = 12.sp)
                                Text(text = "🩸 Total Donations: ${donor.totalDonations} times · Last Donated: ${donor.lastDonationDate}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Button(
                                        onClick = { /* Simulated Call */ },
                                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(text = LanguageManager.getString("call_donor", language), fontSize = 12.sp)
                                    }

                                    Button(
                                        onClick = { /* Simulated WhatsApp */ },
                                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryGreen),
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Default.Message, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(text = LanguageManager.getString("whatsapp_donor", language), fontSize = 12.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

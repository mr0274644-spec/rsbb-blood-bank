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
import com.example.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BloodRequestScreen(
    language: AppLanguage,
    requests: List<BloodRequestEntity>,
    selectedEmergencyFilter: String?,
    onEmergencyFilterChange: (String?) -> Unit,
    onSubmitRequest: (
        patientName: String,
        bloodGroup: String,
        units: Int,
        hospital: String,
        district: String,
        upazila: String,
        requiredDate: String,
        contactNumber: String,
        emergencyLevel: String,
        notes: String
    ) -> Unit,
    onStatusChange: (Int, String) -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }

    val filteredRequests = requests.filter { request ->
        selectedEmergencyFilter == null || request.emergencyLevel == selectedEmergencyFilter
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = { showDialog = true },
                containerColor = PrimaryRed,
                contentColor = Color.White,
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "রক্তের আবেদন করুন" else "Request Blood",
                        fontWeight = FontWeight.Bold
                    )
                },
                modifier = Modifier.testTag("fab_request_blood")
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Screen Header
            Surface(
                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "জরুরি রক্তের আবেদনসমূহ" else "Emergency Blood Requests",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (language == AppLanguage.BANGLA) "রোগীদের জন্য রক্ত দিতে নিকটস্থ যেকোনো রিকোয়েস্টে সরাসরি কল করুন।" else "Connect directly with patient families in need across Bangladesh.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Emergency Level Filters
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        item {
                            FilterChip(
                                selected = selectedEmergencyFilter == null,
                                onClick = { onEmergencyFilterChange(null) },
                                label = { Text(if (language == AppLanguage.BANGLA) "সব লেভেল" else "All Levels") }
                            )
                        }
                        listOf("CRITICAL", "URGENT", "NORMAL").forEach { level ->
                            item {
                                FilterChip(
                                    selected = selectedEmergencyFilter == level,
                                    onClick = { onEmergencyFilterChange(if (selectedEmergencyFilter == level) null else level) },
                                    label = { Text(level) }
                                )
                            }
                        }
                    }
                }
            }

            // Requests List
            if (filteredRequests.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "কোনো রক্তের রিকোয়েস্ট পাওয়া যায়নি।" else "No blood requests found for this filter.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(filteredRequests) { req ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(16.dp),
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
                                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                                    ) {
                                        Surface(
                                            shape = CircleShape,
                                            color = PrimaryRed,
                                            contentColor = Color.White
                                        ) {
                                            Text(
                                                text = req.bloodGroup,
                                                fontWeight = FontWeight.Black,
                                                fontSize = 18.sp,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }

                                        Column {
                                            Text(
                                                text = req.patientName,
                                                fontWeight = FontWeight.Bold,
                                                fontSize = 16.sp
                                            )
                                            Text(
                                                text = "🩸 ${req.unitsNeeded} Bag(s) Needed",
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.SemiBold,
                                                color = PrimaryRed
                                            )
                                        }
                                    }

                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = when (req.emergencyLevel) {
                                            "CRITICAL" -> CriticalBadge
                                            "URGENT" -> UrgentBadge
                                            else -> NormalBadge
                                        },
                                        contentColor = Color.White
                                    ) {
                                        Text(
                                            text = req.emergencyLevel,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))

                                Text(text = "🏥 ${req.hospital}", fontSize = 13.sp)
                                Text(text = "📍 ${req.district} ${if (req.upazila.isNotBlank()) "(${req.upazila})" else ""}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(text = "📅 Required: ${req.requiredDate}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                                if (req.notes.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "📝 ${req.notes}",
                                        fontSize = 12.sp,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(6.dp),
                                        color = when (req.status) {
                                            "COMPLETED" -> SuccessGreen
                                            "MATCHED" -> SecondaryGreen
                                            else -> PrimaryRed.copy(alpha = 0.2f)
                                        },
                                        contentColor = if (req.status == "COMPLETED" || req.status == "MATCHED") Color.White else PrimaryRed
                                    ) {
                                        Text(
                                            text = "Status: ${req.status}",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                        )
                                    }

                                    Button(
                                        onClick = { /* Simulated Call */ },
                                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryGreen),
                                        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                                    ) {
                                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(text = req.contactNumber, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    // Modal Dialog to create a new Emergency Blood Request
    if (showDialog) {
        NewBloodRequestDialog(
            language = language,
            onDismiss = { showDialog = false },
            onSubmit = { pName, bg, units, hosp, dist, upazila, rDate, contact, level, notes ->
                onSubmitRequest(pName, bg, units, hosp, dist, upazila, rDate, contact, level, notes)
                showDialog = false
            }
        )
    }
}

@Composable
fun NewBloodRequestDialog(
    language: AppLanguage,
    onDismiss: () -> Unit,
    onSubmit: (
        patientName: String,
        bloodGroup: String,
        units: Int,
        hospital: String,
        district: String,
        upazila: String,
        requiredDate: String,
        contactNumber: String,
        emergencyLevel: String,
        notes: String
    ) -> Unit
) {
    var patientName by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("O+") }
    var unitsText by remember { mutableStateOf("1") }
    var hospital by remember { mutableStateOf("") }
    var district by remember { mutableStateOf("Dhaka") }
    var upazila by remember { mutableStateOf("") }
    var requiredDate by remember { mutableStateOf("Today") }
    var contactNumber by remember { mutableStateOf("") }
    var emergencyLevel by remember { mutableStateOf("CRITICAL") }
    var notes by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = if (language == AppLanguage.BANGLA) "জরুরি রক্তের রিকোয়েস্ট করুন" else "Submit Blood Request",
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = patientName,
                    onValueChange = { patientName = it },
                    label = { Text("Patient Name") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("input_patient_name")
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = bloodGroup,
                        onValueChange = { bloodGroup = it },
                        label = { Text("Blood Group (e.g. O+)") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_blood_group")
                    )
                    OutlinedTextField(
                        value = unitsText,
                        onValueChange = { unitsText = it },
                        label = { Text("Bags") },
                        modifier = Modifier.weight(0.5f)
                    )
                }

                OutlinedTextField(
                    value = hospital,
                    onValueChange = { hospital = it },
                    label = { Text("Hospital & Ward") },
                    modifier = Modifier.fillMaxWidth()
                )

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = district,
                        onValueChange = { district = it },
                        label = { Text("District") },
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedTextField(
                        value = contactNumber,
                        onValueChange = { contactNumber = it },
                        label = { Text("Contact Number") },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("input_contact_number")
                    )
                }

                OutlinedTextField(
                    value = emergencyLevel,
                    onValueChange = { emergencyLevel = it },
                    label = { Text("Emergency (CRITICAL / URGENT)") },
                    modifier = Modifier.fillMaxWidth()
                )

                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Additional Details") },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (patientName.isNotBlank() && contactNumber.isNotBlank()) {
                        onSubmit(
                            patientName,
                            bloodGroup,
                            unitsText.toIntOrNull() ?: 1,
                            hospital,
                            district,
                            upazila,
                            requiredDate,
                            contactNumber,
                            emergencyLevel,
                            notes
                        )
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                modifier = Modifier.testTag("btn_submit_blood_request")
            ) {
                Text(if (language == AppLanguage.BANGLA) "জমা দিন" else "Submit Request")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (language == AppLanguage.BANGLA) "বাতিল" else "Cancel")
            }
        }
    )
}

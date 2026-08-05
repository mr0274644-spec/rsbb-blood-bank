package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.HowToReg
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.EventEntity
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@Composable
fun EventsScreen(
    language: AppLanguage,
    events: List<EventEntity>,
    onToggleRegistration: (Int, Boolean) -> Unit
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.height(140.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_blood_camp_1785953431271),
                        contentDescription = "Blood Camp Event",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "আরএসবিবি রক্তদান ক্যাম্প ও কার্যক্রম" else "RSBB Blood Camps & Awareness Drives",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (language == AppLanguage.BANGLA) "সারাদেশে আয়োজিত রক্তদান ক্যাম্প ও সচেতনতামূলক ইভেন্টে যোগ দিন।" else "Participate in local blood donation drives and volunteer campaigns across Bangladesh.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        items(events) { event ->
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
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = PrimaryRed,
                            contentColor = Color.White
                        ) {
                            Text(
                                text = event.category,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }

                        Text(
                            text = "📍 ${event.district}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = SecondaryGreen
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = event.title,
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(text = "📅 ${event.date} · ⏰ ${event.time}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    Text(text = "🏛️ ${event.location}", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = event.description,
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        lineHeight = 16.sp
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onToggleRegistration(event.id, event.isRegistered) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (event.isRegistered) SecondaryGreen else PrimaryRed
                        ),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(
                            if (event.isRegistered) Icons.Default.HowToReg else Icons.Default.Event,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (event.isRegistered)
                                (if (language == AppLanguage.BANGLA) "আপনি নিবন্ধিত (নিবন্ধন বাতিল)" else "Registered (Click to Cancel)")
                            else
                                (if (language == AppLanguage.BANGLA) "ইভেন্টে নিবন্ধন করুন" else "Register for Event"),
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

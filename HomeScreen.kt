package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.*
import com.example.data.local.InitialData
import com.example.ui.components.*
import com.example.ui.language.LanguageManager
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    language: AppLanguage,
    bloodRequests: List<BloodRequestEntity>,
    events: List<EventEntity>,
    stories: List<SuccessStoryEntity>,
    onNavigate: (NavigationScreen) -> Unit,
    onRequestBloodClick: () -> Unit,
    onBecomeDonorClick: () -> Unit,
    onVolunteerClick: () -> Unit
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        // Hero Banner Section
        HeroBannerSection(
            language = language,
            onBecomeDonorClick = onBecomeDonorClick,
            onRequestBloodClick = onRequestBloodClick,
            onJoinRSBBClick = { onNavigate(NavigationScreen.BECOME_DONOR) },
            onVolunteerClick = onVolunteerClick
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Emergency Quick Call / Request Bar
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(16.dp),
            color = PrimaryRed,
            contentColor = Color.White
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "🚨 জরুরি রক্তের প্রয়োজন?" else "🚨 Need Emergency Blood?",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = LanguageManager.getString("emergency_hotline", language),
                        fontSize = 12.sp,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                Button(
                    onClick = onRequestBloodClick,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = PrimaryRed),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.testTag("btn_home_quick_request")
                ) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "রিকোয়েস্ট দিন" else "Submit Request",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Live Impact Statistics
        LiveStatsSection(
            stats = InitialData.LIVE_STATS,
            language = language
        )

        // Emergency Blood Requests Carousel Preview
        Column(
            modifier = Modifier.padding(vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(Icons.Default.Bloodtype, contentDescription = null, tint = PrimaryRed)
                    Text(
                        text = if (language == AppLanguage.BANGLA) "জরুরি রক্তের রিকোয়েস্টসমূহ" else "Urgent Blood Requests",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                TextButton(onClick = { onNavigate(NavigationScreen.BLOOD_REQUEST) }) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "সব দেখুন" else "View All",
                        color = PrimaryRed,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(bloodRequests.take(4)) { request ->
                    Card(
                        modifier = Modifier
                            .width(260.dp)
                            .clickable { onNavigate(NavigationScreen.BLOOD_REQUEST) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = PrimaryRed,
                                    contentColor = Color.White
                                ) {
                                    Text(
                                        text = request.bloodGroup,
                                        fontWeight = FontWeight.Black,
                                        fontSize = 16.sp,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }

                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = when (request.emergencyLevel) {
                                        "CRITICAL" -> CriticalBadge
                                        "URGENT" -> UrgentBadge
                                        else -> NormalBadge
                                    },
                                    contentColor = Color.White
                                ) {
                                    Text(
                                        text = request.emergencyLevel,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = request.patientName,
                                fontWeight = FontWeight.Bold,
                                fontSize = 15.sp,
                                maxLines = 1
                            )

                            Text(
                                text = "🏥 ${request.hospital}",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1
                            )

                            Text(
                                text = "📍 ${request.district} · Needed: ${request.requiredDate}",
                                fontSize = 11.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            Spacer(modifier = Modifier.height(10.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "📞 ${request.contactNumber}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = SecondaryGreen
                                )

                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer
                                ) {
                                    Text(
                                        text = request.status,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Blood Compatibility Matrix
        BloodCompatibilitySection(language = language)

        // Upcoming Camps & Events Banner
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column {
                Box(modifier = Modifier.height(150.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.img_blood_camp_1785953431271),
                        contentDescription = "Blood Camp",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "পরবর্তী রক্তদান ক্যাম্প ও কার্যক্রম" else "Upcoming Blood Camps & Events",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (language == AppLanguage.BANGLA) "আরএসবিবি-র সাথে রক্তদান শিবিরের আয়োজন করুন অথবা নিকটস্থ ক্যাম্পে অংশ নিন।" else "Join RSBB volunteers at local blood drives across Bangladesh.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = { onNavigate(NavigationScreen.EVENTS) },
                        colors = ButtonDefaults.buttonColors(containerColor = SecondaryGreen),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Icon(Icons.Default.Event, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.BANGLA) "ইভেন্টের সময়সূচী দেখুন" else "View Event Schedule",
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Success Story Spotlight Card
        if (stories.isNotEmpty()) {
            val story = stories.first()
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_success_story_1785953449822),
                        contentDescription = "Success Story",
                        modifier = Modifier
                            .size(90.dp)
                            .clip(RoundedCornerShape(12.dp)),
                        contentScale = ContentScale.Crop
                    )

                    Column {
                        Text(
                            text = "❤️ ${story.patientName}",
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp
                        )
                        Text(
                            text = story.storyContent,
                            fontSize = 11.sp,
                            maxLines = 3,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "— Hero Donor: ${story.donorName} (${story.district})",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = PrimaryRed
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

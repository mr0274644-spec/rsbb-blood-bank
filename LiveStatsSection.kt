package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.model.LiveStats
import com.example.ui.language.LanguageManager
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@Composable
fun LiveStatsSection(
    stats: LiveStats,
    language: AppLanguage
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    Icons.Default.QueryStats,
                    contentDescription = null,
                    tint = PrimaryRed
                )
                Text(
                    text = if (language == AppLanguage.BANGLA) "লাইভ পরিসংখ্যান ও প্রভাব" else "Live Impact Statistics",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            val statItems = listOf(
                StatCardData(
                    label = LanguageManager.getString("stats_members", language),
                    count = "${stats.totalMembers}+",
                    icon = Icons.Default.Groups,
                    color = PrimaryRed
                ),
                StatCardData(
                    label = LanguageManager.getString("stats_donors", language),
                    count = "${stats.registeredDonors}+",
                    icon = Icons.Default.Favorite,
                    color = PrimaryRed
                ),
                StatCardData(
                    label = LanguageManager.getString("stats_requests", language),
                    count = "${stats.requestsCompleted}+",
                    icon = Icons.Default.TaskAlt,
                    color = SecondaryGreen
                ),
                StatCardData(
                    label = LanguageManager.getString("stats_lives", language),
                    count = "${stats.livesSaved}+",
                    icon = Icons.Default.HealthAndSafety,
                    color = SecondaryGreen
                ),
                StatCardData(
                    label = LanguageManager.getString("stats_volunteers", language),
                    count = "${stats.activeVolunteers}+",
                    icon = Icons.Default.VolunteerActivism,
                    color = PrimaryRed
                ),
                StatCardData(
                    label = LanguageManager.getString("stats_camps", language),
                    count = "${stats.bloodCampsOrganized}+",
                    icon = Icons.Default.Campaign,
                    color = SecondaryGreen
                )
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                statItems.chunked(2).forEach { rowItems ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        rowItems.forEach { item ->
                            StatCard(
                                item = item,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                }
            }
        }
    }
}

private data class StatCardData(
    val label: String,
    val count: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
private fun StatCard(
    item: StatCardData,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface,
        tonalElevation = 2.dp
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                shape = RoundedCornerShape(8.dp),
                color = item.color.copy(alpha = 0.12f)
            ) {
                Icon(
                    item.icon,
                    contentDescription = null,
                    tint = item.color,
                    modifier = Modifier
                        .padding(8.dp)
                        .size(22.dp)
                )
            }

            Column {
                Text(
                    text = item.count,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black,
                    color = item.color
                )
                Text(
                    text = item.label,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 14.sp
                )
            }
        }
    }
}

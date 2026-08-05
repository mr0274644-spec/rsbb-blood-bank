package com.example.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.data.local.InitialData
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

data class CompatibilityInfo(
    val bloodGroup: String,
    val canGiveTo: List<String>,
    val canReceiveFrom: List<String>,
    val noteEn: String,
    val noteBn: String
)

val COMPATIBILITY_MAP = mapOf(
    "O-" to CompatibilityInfo(
        "O-",
        listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"),
        listOf("O-"),
        "Universal Red Cell Donor: Can donate to ALL blood groups!",
        "সর্বজনীন রক্তদাতা: যে কোনো গ্রুপের রোগীকে রক্ত দিতে পারেন!"
    ),
    "O+" to CompatibilityInfo(
        "O+",
        listOf("O+", "A+", "B+", "AB+"),
        listOf("O+", "O-"),
        "Most common blood group in Bangladesh. Can give to all positive blood types.",
        "বাংলাদেশের সর্বাধিক প্রচলিত গ্রুপের একটি। সকল পজিটিভ গ্রুপকে দেওয়া যায়।"
    ),
    "A-" to CompatibilityInfo(
        "A-",
        listOf("A+", "A-", "AB+", "AB-"),
        listOf("A-", "O-"),
        "Can donate to both A and AB blood types.",
        "A এবং AB উভয় গ্রুপের পজিটিভ ও নেগেটিভ রোগীদের দেওয়া যায়।"
    ),
    "A+" to CompatibilityInfo(
        "A+",
        listOf("A+", "AB+"),
        listOf("A+", "A-", "O+", "O-"),
        "Can give to A+ and AB+. Can receive from A+, A-, O+, O-.",
        "A+ এবং AB+ রোগীদের রক্ত দিতে পারেন।"
    ),
    "B-" to CompatibilityInfo(
        "B-",
        listOf("B+", "B-", "AB+", "AB-"),
        listOf("B-", "O-"),
        "Rare negative blood group. Can donate to B and AB blood types.",
        "বিরল নেগেটিভ গ্রুপ। B এবং AB রোগীদের রক্ত দিতে পারেন।"
    ),
    "B+" to CompatibilityInfo(
        "B+",
        listOf("B+", "AB+"),
        listOf("B+", "B-", "O+", "O-"),
        "Very common in Bangladesh. Can give to B+ and AB+.",
        "বাংলাদেশের অন্যতম প্রধান গ্রুপ। B+ ও AB+ রোগীদের দেওয়া যায়।"
    ),
    "AB-" to CompatibilityInfo(
        "AB-",
        listOf("AB+", "AB-"),
        listOf("AB-", "A-", "B-", "O-"),
        "Can donate to AB+ and AB-.",
        "AB+ ও AB- রোগীদের রক্ত দিতে পারেন।"
    ),
    "AB+" to CompatibilityInfo(
        "AB+",
        listOf("AB+"),
        listOf("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"),
        "Universal Receiver: Can receive blood from ALL blood groups!",
        "সর্বজনীন গ্রহীতা: যে কোনো গ্রুপের ব্যক্তির কাছ থেকে রক্ত নিতে পারেন!"
    )
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BloodCompatibilitySection(
    language: AppLanguage
) {
    var selectedGroup by remember { mutableStateOf("O-") }
    val info = COMPATIBILITY_MAP[selectedGroup] ?: COMPATIBILITY_MAP["O-"]!!

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(Icons.Default.WaterDrop, contentDescription = null, tint = PrimaryRed)
                Text(
                    text = if (language == AppLanguage.BANGLA) "রক্তের গ্রুপের সামঞ্জস্যতা চার্ট" else "Interactive Blood Compatibility",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }

            Text(
                text = if (language == AppLanguage.BANGLA) "যে কোনো গ্রুপ নির্বাচন করে দেখুন কে কাকে রক্ত দিতে বা নিতে পারে:" else "Tap any blood group to see who can give & receive:",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
            )

            // Blood Group Selector Chips
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(items = InitialData.BLOOD_GROUPS) { group ->
                    val isSelected = group == selectedGroup
                    Surface(
                        onClick = { selectedGroup = group },
                        shape = CircleShape,
                        color = if (isSelected) PrimaryRed else MaterialTheme.colorScheme.surfaceVariant,
                        contentColor = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.testTag("blood_chip_$group")
                    ) {
                        Text(
                            text = group,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Compatibility Info Box
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = PrimaryRed,
                            contentColor = Color.White
                        ) {
                            Text(
                                text = info.bloodGroup,
                                fontWeight = FontWeight.Black,
                                fontSize = 16.sp,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }

                        Text(
                            text = if (language == AppLanguage.BANGLA) info.noteBn else info.noteEn,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.weight(1f)
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        // Can Give To Box
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (language == AppLanguage.BANGLA) "রক্ত দিতে পারবেন (Give To):" else "Can Donate To:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = PrimaryRed
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                info.canGiveTo.forEach { targetGroup ->
                                    SuggestionChip(
                                        onClick = { },
                                        label = { Text(targetGroup, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                                        colors = SuggestionChipDefaults.suggestionChipColors(
                                            containerColor = PrimaryRed.copy(alpha = 0.15f),
                                            labelColor = PrimaryRed
                                        )
                                    )
                                }
                            }
                        }

                        // Can Receive From Box
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (language == AppLanguage.BANGLA) "রক্ত নিতে পারবেন (Receive From):" else "Can Receive From:",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = SecondaryGreen
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                info.canReceiveFrom.forEach { sourceGroup ->
                                    SuggestionChip(
                                        onClick = { },
                                        label = { Text(sourceGroup, fontWeight = FontWeight.Bold, fontSize = 11.sp) },
                                        colors = SuggestionChipDefaults.suggestionChipColors(
                                            containerColor = SecondaryGreen.copy(alpha = 0.15f),
                                            labelColor = SecondaryGreen
                                        )
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

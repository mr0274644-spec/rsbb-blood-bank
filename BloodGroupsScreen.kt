package com.example.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.WaterDrop
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.AppLanguage
import com.example.ui.components.BloodCompatibilitySection
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@Composable
fun BloodGroupsScreen(
    language: AppLanguage
) {
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
    ) {
        BloodCompatibilitySection(language = language)

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.Info, contentDescription = null, tint = PrimaryRed)
                    Text(
                        text = if (language == AppLanguage.BANGLA) "বাংলাদেশে দুর্লভ রক্তের গ্রুপসমূহ" else "Rare Blood Groups in Bangladesh",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (language == AppLanguage.BANGLA)
                        "• O- (ও নেগেটিভ): জনসংখ্যার ১% এরও কম। সবচেয়ে চাহিদাপূর্ণ দুর্লভ গ্রুপ।\n" +
                        "• AB- (এবি নেগেটিভ): অত্যন্ত দুর্লভ গ্রুপ।\n" +
                        "• Bombay Blood Group (বোম্বে ব্লাড গ্রুপ): প্রতি ১০ লাখে ১ জনের পাওয়া যায়।"
                    else
                        "• O- Negative: Less than 1% of population in Bangladesh. Highest emergency demand.\n" +
                        "• AB- Negative: Very rare blood group.\n" +
                        "• Bombay Phenotype (hh): Exceptionally rare blood group found in 1 in 1,000,000 people.",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == AppLanguage.BANGLA) "রক্তদানের স্বাস্থ্যবিধি নির্দেশিকা" else "Blood Donation Health Guidelines",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (language == AppLanguage.BANGLA)
                        "১. বয়স: ১৮ থেকে ৬০ বছর।\n" +
                        "২. ওজন: ন্যূনতম ৪৫ কেজি।\n" +
                        "৩. হিমোগ্লোবিন: ন্যূনতম ১২.৫ গ্রাম/ডিএল।\n" +
                        "৪. বিরতি: শেষ রক্তদানের ৩ মাস (পুরুষ) বা ৪ মাস (নারী) পর আবার রক্ত দেওয়া যাবে।\n" +
                        "৫. রক্তদানের আগে প্রচুর পানি ও পুষ্টিকর খাবার গ্রহণ করুন।"
                    else
                        "1. Age: 18 to 60 years old.\n" +
                        "2. Weight: Minimum 45 kg.\n" +
                        "3. Hemoglobin Level: Minimum 12.5 g/dL.\n" +
                        "4. Interval: Every 90 days for men, 120 days for women.\n" +
                        "5. Hydrate well and eat a light healthy meal before donating.",
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

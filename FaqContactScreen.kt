package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import com.example.data.model.FAQItem
import com.example.data.model.AppLanguage
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@Composable
fun FaqContactScreen(
    language: AppLanguage,
    faqs: List<FAQItem>
) {
    var contactName by remember { mutableStateOf("") }
    var contactPhone by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var messageSent by remember { mutableStateOf(false) }

    var expandedFaqIndex by remember { mutableStateOf<Int?>(0) }

    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Office & Emergency Contact Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(Icons.Default.ContactSupport, contentDescription = null, tint = PrimaryRed)
                    Text(
                        text = if (language == AppLanguage.BANGLA) "যোগাযোগ ও জরুরি হটলাইন" else "Contact & Emergency Hotline",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(shape = CircleShape, color = PrimaryRed, contentColor = Color.White) {
                        Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.padding(8.dp).size(20.dp))
                    }
                    Column {
                        Text(text = "24/7 Emergency Hotline", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "+8801700-001111", fontSize = 16.sp, fontWeight = FontWeight.Black, color = PrimaryRed)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(shape = CircleShape, color = SecondaryGreen, contentColor = Color.White) {
                        Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.padding(8.dp).size(20.dp))
                    }
                    Column {
                        Text(text = "Official Email", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "info@rsbb.org / support@rsbb.org", fontSize = 14.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Surface(shape = CircleShape, color = PrimaryRed.copy(alpha = 0.2f), contentColor = PrimaryRed) {
                        Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.padding(8.dp).size(20.dp))
                    }
                    Column {
                        Text(text = "Central Office Address", fontSize = 11.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(text = "Level 4, Humanitarian Plaza, Shahbagh, Dhaka-1000, Bangladesh", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Social Media Badges (Facebook, WhatsApp, YouTube, Instagram)
                Text(
                    text = if (language == AppLanguage.BANGLA) "সোশ্যাল মিডিয়াতে সংযুক্ত থাকুন:" else "Follow RSBB Social Channels:",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("Facebook", "WhatsApp", "YouTube", "Instagram").forEach { platform ->
                        Surface(
                            onClick = { /* Simulated Link */ },
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(
                                text = platform,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = PrimaryRed
                            )
                        }
                    }
                }
            }
        }

        // Contact Form Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == AppLanguage.BANGLA) "আমাদের বার্তা পাঠান" else "Send Us a Message",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                if (messageSent) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = SecondaryGreen.copy(alpha = 0.15f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = if (language == AppLanguage.BANGLA) "✅ আপনার বার্তা সফলভাবে পাঠানো হয়েছে! আরএসবিবি টিম শীঘ্রই উত্তর দেবে।" else "✅ Your message has been sent successfully! RSBB team will reply shortly.",
                            color = SecondaryGreen,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                } else {
                    OutlinedTextField(
                        value = contactName,
                        onValueChange = { contactName = it },
                        label = { Text("Your Name") },
                        modifier = Modifier.fillMaxWidth().testTag("input_contact_msg_name")
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = contactPhone,
                        onValueChange = { contactPhone = it },
                        label = { Text("Phone / Email") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = message,
                        onValueChange = { message = it },
                        label = { Text("Your Inquiry or Suggestion") },
                        modifier = Modifier.fillMaxWidth().height(90.dp)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (contactName.isNotBlank() && message.isNotBlank()) {
                                messageSent = true
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = PrimaryRed),
                        modifier = Modifier.fillMaxWidth().testTag("btn_send_contact_msg")
                    ) {
                        Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = if (language == AppLanguage.BANGLA) "বার্তা পাঠান" else "Send Message", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // FAQ Accordion Section
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = if (language == AppLanguage.BANGLA) "সাধারণ প্রশ্নোত্তর (FAQ)" else "Frequently Asked Questions (FAQ)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                faqs.forEachIndexed { index, faq ->
                    val isExpanded = expandedFaqIndex == index
                    val question = if (language == AppLanguage.BANGLA) faq.questionBn else faq.questionEn
                    val answer = if (language == AppLanguage.BANGLA) faq.answerBn else faq.answerEn

                    Surface(
                        onClick = { expandedFaqIndex = if (isExpanded) null else index },
                        shape = RoundedCornerShape(10.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "❓ $question",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    modifier = Modifier.weight(1f)
                                )
                                Icon(
                                    if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                                    contentDescription = null
                                )
                            }

                            AnimatedVisibility(visible = isExpanded) {
                                Column {
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = answer,
                                        fontSize = 12.sp,
                                        lineHeight = 17.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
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

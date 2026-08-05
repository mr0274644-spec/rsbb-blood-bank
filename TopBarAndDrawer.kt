package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.data.model.NavigationScreen
import com.example.ui.theme.PrimaryRed
import com.example.ui.theme.SecondaryGreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RSBBTopAppBar(
    language: AppLanguage,
    isDarkTheme: Boolean,
    onMenuClick: () -> Unit,
    onLanguageToggle: () -> Unit,
    onThemeToggle: () -> Unit,
    onEmergencyCall: () -> Unit
) {
    TopAppBar(
        title = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = PrimaryRed,
                    modifier = Modifier.size(38.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Image(
                            painter = painterResource(id = R.drawable.img_app_icon_1785953399808),
                            contentDescription = "RSBB Logo",
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
                Column {
                    Text(
                        text = if (language == AppLanguage.BANGLA) "আরএসবিবি ব্লাড ব্যাংক" else "RSBB Blood Bank",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (language == AppLanguage.BANGLA) "রক্তদান · মানবসেবা · বাংলাদেশ" else "Rapidly Spread Blood Bank",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        },
        navigationIcon = {
            IconButton(
                onClick = onMenuClick,
                modifier = Modifier.testTag("btn_navigation_drawer")
            ) {
                Icon(Icons.Default.Menu, contentDescription = "Menu")
            }
        },
        actions = {
            // Language Switcher Pill (BN / EN)
            Surface(
                onClick = onLanguageToggle,
                shape = RoundedCornerShape(20.dp),
                color = SecondaryGreen,
                contentColor = Color.White,
                modifier = Modifier
                    .padding(end = 4.dp)
                    .testTag("btn_language_toggle")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        Icons.Outlined.Translate,
                        contentDescription = "Language",
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (language == AppLanguage.ENGLISH) "বাংলা" else "EN",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Dark Mode Toggle
            IconButton(
                onClick = onThemeToggle,
                modifier = Modifier.testTag("btn_theme_toggle")
            ) {
                Icon(
                    if (isDarkTheme) Icons.Default.LightMode else Icons.Default.DarkMode,
                    contentDescription = "Theme Toggle"
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    )
}

@Composable
fun RSBBDrawerContent(
    currentScreen: NavigationScreen,
    language: AppLanguage,
    onSelectScreen: (NavigationScreen) -> Unit,
    onCloseDrawer: () -> Unit
) {
    ModalDrawerSheet(
        modifier = Modifier.width(310.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Drawer Header Banner
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(PrimaryRed, SecondaryGreen)
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Surface(
                        shape = CircleShape,
                        color = Color.White,
                        modifier = Modifier.size(54.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Image(
                                painter = painterResource(id = R.drawable.img_app_icon_1785953399808),
                                contentDescription = "RSBB Logo",
                                modifier = Modifier.size(42.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Rapidly Spread Blood Bank",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (language == AppLanguage.BANGLA)
                            "স্বেচ্ছাসেবী রক্তদান সংস্থা · বাংলাদেশ"
                        else "Volunteer Blood Donation Network · Bangladesh",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Navigation Items
            NavigationScreen.values().forEach { screen ->
                val isSelected = currentScreen == screen
                val title = if (language == AppLanguage.BANGLA) screen.titleBn else screen.titleEn
                val icon = when (screen) {
                    NavigationScreen.HOME -> Icons.Default.Home
                    NavigationScreen.BLOOD_REQUEST -> Icons.Default.Bloodtype
                    NavigationScreen.DONOR_DIRECTORY -> Icons.Default.Search
                    NavigationScreen.BECOME_DONOR -> Icons.Default.PersonAdd
                    NavigationScreen.BLOOD_GROUPS -> Icons.Default.WaterDrop
                    NavigationScreen.EVENTS -> Icons.Default.Event
                    NavigationScreen.GALLERY -> Icons.Default.PhotoLibrary
                    NavigationScreen.SUCCESS_STORIES -> Icons.Default.Favorite
                    NavigationScreen.BLOG -> Icons.Default.Article
                    NavigationScreen.VOLUNTEER -> Icons.Default.VolunteerActivism
                    NavigationScreen.OUR_TEAM -> Icons.Default.Groups
                    NavigationScreen.FAQ_CONTACT -> Icons.Default.ContactSupport
                    NavigationScreen.DONOR_CARD -> Icons.Default.Badge
                    NavigationScreen.ADMIN_DASHBOARD -> Icons.Default.Dashboard
                }

                NavigationDrawerItem(
                    label = { Text(text = title, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal) },
                    selected = isSelected,
                    onClick = {
                        onSelectScreen(screen)
                        onCloseDrawer()
                    },
                    icon = { Icon(icon, contentDescription = title) },
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 2.dp)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

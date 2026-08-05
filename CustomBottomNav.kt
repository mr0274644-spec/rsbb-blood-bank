package com.example.ui.components

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import com.example.data.model.AppLanguage
import com.example.data.model.NavigationScreen

@Composable
fun RSBBCustomBottomNav(
    currentScreen: NavigationScreen,
    language: AppLanguage,
    onSelectScreen: (NavigationScreen) -> Unit
) {
    val items = listOf(
        NavigationScreen.HOME to (Icons.Filled.Home to Icons.Outlined.Home),
        NavigationScreen.BLOOD_REQUEST to (Icons.Filled.Bloodtype to Icons.Outlined.Bloodtype),
        NavigationScreen.DONOR_DIRECTORY to (Icons.Filled.Search to Icons.Outlined.Search),
        NavigationScreen.EVENTS to (Icons.Filled.Event to Icons.Outlined.Event),
        NavigationScreen.DONOR_CARD to (Icons.Filled.Badge to Icons.Outlined.Badge)
    )

    NavigationBar(
        windowInsets = WindowInsets.navigationBars,
        containerColor = MaterialTheme.colorScheme.surface
    ) {
        items.forEach { (screen, icons) ->
            val isSelected = currentScreen == screen
            val title = if (language == AppLanguage.BANGLA) screen.titleBn else screen.titleEn

            NavigationBarItem(
                selected = isSelected,
                onClick = { onSelectScreen(screen) },
                icon = {
                    Icon(
                        if (isSelected) icons.first else icons.second,
                        contentDescription = title
                    )
                },
                label = {
                    Text(
                        text = title,
                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                    )
                },
                modifier = Modifier.testTag("nav_${screen.route}")
            )
        }
    }
}

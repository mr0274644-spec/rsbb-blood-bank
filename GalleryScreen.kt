package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AppLanguage
import com.example.ui.theme.PrimaryRed

data class GalleryItem(
    val titleEn: String,
    val titleBn: String,
    val category: String,
    val imageRes: Int
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GalleryScreen(
    language: AppLanguage
) {
    var selectedCategory by remember { mutableStateOf("All") }

    val items = listOf(
        GalleryItem("Dhaka University Blood Camp", "ঢাকা বিশ্ববিদ্যালয় রক্তদান ক্যাম্প", "Blood Donation", R.drawable.img_blood_camp_1785953431271),
        GalleryItem("RSBB Youth Volunteers Drive", "আরএসবিবি যুব স্বেচ্ছাসেবক দল", "Volunteers", R.drawable.img_hero_banner_1785953414595),
        GalleryItem("Thalassemia Patient Recovery", "থ্যালাসেমিয়া রোগীর আরোগ্য", "Success Stories", R.drawable.img_success_story_1785953449822),
        GalleryItem("Chittagong Awareness Campaign", "চট্টগ্রাম রক্তদান সচেতনতা পদযাত্রা", "Awareness Campaign", R.drawable.img_blood_camp_1785953431271),
        GalleryItem("National Volunteer Award 2026", "জাতীয় স্বেচ্ছাসেবী সম্মাননা ২০২৬", "Awards", R.drawable.img_hero_banner_1785953414595)
    )

    val categories = listOf("All", "Blood Donation", "Volunteers", "Awareness Campaign", "Awards")

    val filteredItems = items.filter { selectedCategory == "All" || it.category == selectedCategory }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = if (language == AppLanguage.BANGLA) "আরএসবিবি ফটোগ্যালারি" else "RSBB Media Gallery",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Categories Row
        ScrollableTabRow(
            selectedTabIndex = categories.indexOf(selectedCategory).coerceAtLeast(0),
            edgePadding = 0.dp
        ) {
            categories.forEach { cat ->
                Tab(
                    selected = selectedCategory == cat,
                    onClick = { selectedCategory = cat },
                    text = { Text(cat, fontWeight = if (selectedCategory == cat) FontWeight.Bold else FontWeight.Normal) }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(filteredItems) { item ->
                Card(
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column {
                        Image(
                            painter = painterResource(id = item.imageRes),
                            contentDescription = item.titleEn,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(120.dp)
                                .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)),
                            contentScale = ContentScale.Crop
                        )

                        Column(modifier = Modifier.padding(10.dp)) {
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = PrimaryRed.copy(alpha = 0.15f),
                                contentColor = PrimaryRed
                            ) {
                                Text(
                                    text = item.category,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = if (language == AppLanguage.BANGLA) item.titleBn else item.titleEn,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                maxLines = 2
                            )
                        }
                    }
                }
            }
        }
    }
}

package com.egrocery.app.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.egrocery.app.model.*
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*

@Composable
fun HomeScreen(
    onNavigate      : (String) -> Unit,
    onProductClick  : (String) -> Unit,
    onBundleClick   : (String) -> Unit,
    onPopularPackClick: () -> Unit,
    onNewItemsClick : () -> Unit,
    cartCount       : Int = 0,
) {
    var search by remember { mutableStateOf("") }

    MainScaffold(Screen.Home.route, onNavigate, cartCount) { padding ->
        LazyColumn(
            Modifier.fillMaxSize().padding(padding).background(White),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            // ── Top bar ──────────────────────────────────────────
            item {
                Row(
                    Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 20.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton({}) { Icon(Icons.Filled.Menu, null, tint = TextDark) }
                    Spacer(Modifier.weight(1f))
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Current Location", fontSize = 11.sp, color = TextHint)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.LocationOn, null, tint = Green500, modifier = Modifier.size(14.dp))
                            Text("Dhaka, Bangladesh", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    Spacer(Modifier.weight(1f))
                    Box {
                        IconButton({ onNavigate(Screen.Cart.route) }) {
                            Icon(Icons.Outlined.ShoppingCart, null, tint = TextDark)
                        }
                        if (cartCount > 0) Box(
                            Modifier.size(16.dp).clip(CircleShape).background(BadgeRed).align(Alignment.TopEnd),
                            Alignment.Center
                        ) { Text("$cartCount", fontSize = 9.sp, color = TextWhite, fontWeight = FontWeight.Bold) }
                    }
                }
            }

            // ── Search bar ───────────────────────────────────────
            item {
                Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.weight(1f).height(48.dp).clip(RoundedCornerShape(12.dp)).background(LightGray),
                        Alignment.CenterStart
                    ) {
                        Row(Modifier.padding(horizontal = 14.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Search, null, tint = TextHint, modifier = Modifier.size(20.dp))
                            Spacer(Modifier.width(8.dp))
                            Text("Search groceries...", color = TextHint, fontSize = 14.sp)
                        }
                    }
                    Spacer(Modifier.width(10.dp))
                    Box(Modifier.size(48.dp).clip(RoundedCornerShape(12.dp)).background(Green500),
                        Alignment.Center) {
                        Icon(Icons.Filled.Tune, null, tint = White, modifier = Modifier.size(22.dp))
                    }
                }
            }

            // ── Hero banner ──────────────────────────────────────
            item {
                Spacer(Modifier.height(12.dp))
                Box(
                    Modifier.fillMaxWidth().padding(horizontal = 20.dp).height(160.dp)
                        .clip(RoundedCornerShape(20.dp)).background(Green500)
                ) {
                    AsyncImage(
                        "https://images.unsplash.com/photo-1610348725531-843dff563e2c?w=600&q=80",
                        null, contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(Modifier.fillMaxSize().background(
                        Brush.horizontalGradient(listOf(Green700.copy(.85f), Color.Transparent))
                    ))
                    Column(Modifier.align(Alignment.CenterStart).padding(20.dp)) {
                        Text("Order your", fontSize = 14.sp, color = White.copy(.9f))
                        Text("Daily Groceries", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = White)
                        Spacer(Modifier.height(10.dp))
                        Box(Modifier.clip(RoundedCornerShape(8.dp)).background(White)
                            .padding(horizontal = 14.dp, vertical = 6.dp)) {
                            Text("Shop Now", fontSize = 12.sp, color = Green500, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // ── Popular Pack ─────────────────────────────────────
            item { SectionHeader("Popular Pack", onPopularPackClick) }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(Samples.bundles.take(4)) { b ->
                        BundleCard(b.name, b.price, b.imageUrl, b.size) { onBundleClick(b.id) }
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // ── New Items ────────────────────────────────────────
            item { SectionHeader("New Item", onNewItemsClick) }
            item {
                LazyVerticalGrid(
                    GridCells.Fixed(2),
                    Modifier.height(460.dp).padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalArrangement   = Arrangement.spacedBy(12.dp),
                    userScrollEnabled     = false
                ) {
                    items(Samples.products.filter { it.isNew }.take(4)) { p ->
                        ProductCard(p.name, p.price, p.unit, p.imageUrl, p.isNew,
                            onAdd   = {},
                            onClick = { onProductClick(p.id) }
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            // ── Our Daily Item ───────────────────────────────────
            item { SectionHeader("Our Daily Item", {}) }
            item {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(Samples.bundles.takeLast(2)) { b ->
                        BundleCard(b.name, b.price, b.imageUrl, b.size) { onBundleClick(b.id) }
                    }
                }
            }
        }
    }
}

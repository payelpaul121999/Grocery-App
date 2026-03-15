package com.droid.groceryapp.ui.screens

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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.egrocery.app.model.*
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*

// ── New Items grid ────────────────────────────────────────────────
@Composable
fun NewItemsScreen(onBack: () -> Unit, onProductClick: (String) -> Unit) {
    val cats = listOf("All") + Samples.categories
    var selCat by remember { mutableStateOf("All") }
    val shown = if (selCat == "All") Samples.products
                else Samples.products.filter { it.category == selCat }

    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("New Item", onBack)
        // category chips
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(cats) { c ->
                val sel = c == selCat
                Box(
                    Modifier.clip(RoundedCornerShape(20.dp))
                        .background(if (sel) Green500 else Green50)
                        .border(if (!sel) 1.dp else 0.dp, BorderGray, RoundedCornerShape(20.dp))
                        .clickable { selCat = c }
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) { Text(c, fontSize = 13.sp, color = if (sel) White else TextGray,
                    fontWeight = if (sel) FontWeight.SemiBold else FontWeight.Normal) }
            }
        }
        LazyVerticalGrid(
            GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement   = Arrangement.spacedBy(12.dp),
        ) {
            items(shown) { p ->
                ProductCard(p.name, p.price, p.unit, p.imageUrl, p.isNew,
                    onClick = { onProductClick(p.id) })
            }
        }
    }
}

// ── Popular Pack grid ─────────────────────────────────────────────
@Composable
fun PopularPackScreen(onBack: () -> Unit, onBundleClick: (String) -> Unit, onCreatePack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Popular Pack", onBack)
        LazyVerticalGrid(
            GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement   = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(Samples.popularBundles) { b ->
                Card(
                    Modifier.fillMaxWidth().clickable { onBundleClick(b.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = White),
                    elevation = CardDefaults.cardElevation(2.dp)
                ) {
                    Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        AsyncImage(b.imageUrl, null, contentScale = ContentScale.Fit,
                            modifier = Modifier.size(100.dp))
                        Spacer(Modifier.height(6.dp))
                        Text(b.name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
                        Text(b.size,  fontSize = 10.sp, color = TextHint)
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically) {
                            Text("$${"%.0f".format(b.price)}", fontSize = 14.sp,
                                fontWeight = FontWeight.Bold, color = Green500)
                            Box(Modifier.size(28.dp).clip(CircleShape).background(Green500),
                                Alignment.Center) {
                                Icon(Icons.Filled.Add, null, tint = White, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                }
            }
        }
        Column(Modifier.padding(16.dp)) {
            GreenButton("Create Own Pack", onCreatePack, icon = Icons.Outlined.Add)
        }
    }
}

// ── Bundle Details ────────────────────────────────────────────────
@Composable
fun BundleDetailsScreen(bundleId: String, onBack: () -> Unit, onAddToCart: () -> Unit) {
    val bundle = Samples.bundles.find { it.id == bundleId } ?: Samples.bundles.first()
    var qty    by remember { mutableIntStateOf(2) }
    var fav    by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Bundle Details", onBack) {
            IconButton({ fav = !fav }) {
                Icon(if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    null, tint = if (fav) BadgeRed else TextGray)
            }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            // hero image
            Box(
                Modifier.fillMaxWidth().height(220.dp)
                    .padding(horizontal = 20.dp).clip(RoundedCornerShape(20.dp)).background(Green50),
                Alignment.Center
            ) {
                AsyncImage(bundle.imageUrl, null, contentScale = ContentScale.Fit,
                    modifier = Modifier.size(180.dp))
            }
            Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(bundle.name, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("$${bundle.originalPrice}", fontSize = 12.sp, color = TextHint,
                                style = androidx.compose.ui.text.TextStyle(
                                    textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough))
                            Spacer(Modifier.width(8.dp))
                            Text("$${"%.0f".format(bundle.price)}", fontSize = 18.sp,
                                fontWeight = FontWeight.ExtraBold, color = Green500)
                        }
                    }
                    QtyStepper(qty, { if (qty > 1) qty-- }, { qty++ })
                }
                // details row
                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp)) {
                    DetailChip("${bundle.weight}", Icons.Outlined.Scale)
                    Spacer(Modifier.width(8.dp))
                    DetailChip(bundle.size, Icons.Outlined.Inventory2)
                    Spacer(Modifier.width(8.dp))
                    DetailChip("${bundle.rating}★", Icons.Outlined.Star)
                }
                Divider(color = DividerGray)
                Spacer(Modifier.height(12.dp))
                Text("Pack Details", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                bundle.items.forEach { item ->
                    Row(Modifier.fillMaxWidth().padding(vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Box(Modifier.size(8.dp).clip(CircleShape).background(Green500))
                        Spacer(Modifier.width(10.dp))
                        Text(item.name, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        Text(item.amount, fontSize = 13.sp, color = TextHint)
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text("Review", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(6.dp))
                StarRating(bundle.rating, reviews = 45)
            }
        }
        Column(Modifier.padding(16.dp)) { GreenButton("Buy Now", onAddToCart) }
    }
}

@Composable
private fun DetailChip(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(
        Modifier.clip(RoundedCornerShape(8.dp)).background(Green50)
            .padding(horizontal = 10.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, null, tint = Green500, modifier = Modifier.size(14.dp))
        Spacer(Modifier.width(4.dp))
        Text(label, fontSize = 12.sp, color = TextDark)
    }
}

// ── Create My Pack ────────────────────────────────────────────────
@Composable
fun CreateMyPackScreen(onBack: () -> Unit, onCheckout: () -> Unit) {
    var search by remember { mutableStateOf("") }
    val cats   = listOf("Vegetables", "Fruits", "Meat", "Dairy")
    var selCat by remember { mutableStateOf("Vegetables") }
    val selected = remember { mutableStateListOf<String>() }

    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Create My Pack", onBack)
        Column(Modifier.weight(1f)) {
            // search
            Row(Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Box(Modifier.weight(1f).height(44.dp).clip(RoundedCornerShape(10.dp)).background(LightGray),
                    Alignment.CenterStart) {
                    Row(Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Search, null, tint = TextHint, modifier = Modifier.size(18.dp))
                        Spacer(Modifier.width(6.dp))
                        Text("Search Product", color = TextHint, fontSize = 13.sp)
                    }
                }
                Spacer(Modifier.width(8.dp))
                Box(Modifier.size(44.dp).clip(RoundedCornerShape(10.dp)).background(Green500), Alignment.Center) {
                    Icon(Icons.Filled.Search, null, tint = White, modifier = Modifier.size(20.dp))
                }
            }
            // category tabs
            LazyRow(contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(cats) { c ->
                    val sel = c == selCat
                    Box(Modifier.clip(RoundedCornerShape(20.dp))
                        .background(if (sel) Green500 else Green50)
                        .clickable { selCat = c }.padding(horizontal = 14.dp, vertical = 7.dp)) {
                        Text(c, fontSize = 12.sp, color = if (sel) White else TextGray)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            // product grid
            LazyVerticalGrid(
                GridCells.Fixed(3),
                contentPadding = PaddingValues(12.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement   = Arrangement.spacedBy(10.dp)
            ) {
                items(Samples.products.take(6)) { p ->
                    val inPack = p.id in selected
                    Card(
                        Modifier.fillMaxWidth().clickable {
                            if (inPack) selected.remove(p.id) else selected.add(p.id)
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = if (inPack) Green50 else White),
                        border = if (inPack) BorderStroke(1.5.dp, Green500) else null,
                        elevation = CardDefaults.cardElevation(1.dp)
                    ) {
                        Column(Modifier.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            AsyncImage(p.imageUrl, null, contentScale = ContentScale.Fit,
                                modifier = Modifier.size(60.dp))
                            Spacer(Modifier.height(4.dp))
                            Text(p.name, fontSize = 10.sp, textAlign = TextAlign.Center, maxLines = 2)
                            Text("$${p.price}", fontSize = 11.sp, color = Green500, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
        // bottom cart bar
        if (selected.isNotEmpty()) {
            Box(Modifier.fillMaxWidth().background(White)
                .padding(horizontal = 16.dp, vertical = 10.dp)) {
                Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp))
                    .background(Green500).padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    repeat(minOf(selected.size, 4)) {
                        Box(Modifier.size(32.dp).clip(CircleShape).background(White.copy(.3f)).border(1.dp, White, CircleShape))
                        Spacer(Modifier.width((-8).dp))
                    }
                    Spacer(Modifier.weight(1f))
                    Text("$${"%.2f".format(selected.size * 8.0)}", fontSize = 15.sp, fontWeight = FontWeight.Bold, color = White)
                    Spacer(Modifier.width(12.dp))
                    Box(Modifier.clip(RoundedCornerShape(8.dp)).background(White)
                        .clickable(onClick = onCheckout).padding(horizontal = 14.dp, vertical = 8.dp)) {
                        Text("Checkout", fontSize = 13.sp, color = Green500, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

// ── Bundle Page Details ───────────────────────────────────────────
@Composable
fun BundlePageDetailsScreen(onBack: () -> Unit, onCreatePack: () -> Unit) {
    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Bundle Details Page", onBack)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 20.dp)) {
            // summary row
            Row(Modifier.fillMaxWidth().padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween) {
                listOf("Total Item" to "4", "Total Wt." to "2.0 kg", "Price" to "$45.12",
                    "Discount" to "$ 5.32", "Total Price" to "$39.80").forEach { (k, v) ->
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(k, fontSize = 10.sp, color = TextHint)
                        Text(v, fontSize = 12.sp, fontWeight = FontWeight.SemiBold,
                            color = if (k == "Total Price") Green500 else TextDark)
                    }
                }
            }
            Divider(color = DividerGray)
            Spacer(Modifier.height(12.dp))
            Samples.bundleDetailItems.forEach { (name, weight, price) ->
                Row(Modifier.fillMaxWidth().padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(56.dp).clip(RoundedCornerShape(10.dp)).background(Green50),
                        Alignment.Center) {
                        Icon(Icons.Outlined.Eco, null, tint = Green500, modifier = Modifier.size(28.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(name, fontSize = 13.sp, fontWeight = FontWeight.Medium, maxLines = 1)
                        Text(weight, fontSize = 11.sp, color = TextHint)
                    }
                    Text(price, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Green500)
                }
                Divider(color = DividerGray)
            }
        }
        Column(Modifier.padding(16.dp)) {
            GreenButton("Create Bundle Pack", onCreatePack)
        }
    }
}

// ── Product Details ───────────────────────────────────────────────
@Composable
fun ProductDetailsScreen(productId: String, onBack: () -> Unit, onAddToCart: () -> Unit) {
    val product = Samples.products.find { it.id == productId } ?: Samples.products.first()
    var qty     by remember { mutableIntStateOf(1) }
    var fav     by remember { mutableStateOf(false) }

    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Product Details", onBack) {
            IconButton({ fav = !fav }) {
                Icon(if (fav) Icons.Filled.Favorite else Icons.Outlined.FavoriteBorder,
                    null, tint = if (fav) BadgeRed else TextGray)
            }
        }
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            // Hero image
            Box(Modifier.fillMaxWidth().height(240.dp).padding(horizontal = 20.dp)
                .clip(RoundedCornerShape(20.dp)).background(Green50), Alignment.Center) {
                AsyncImage(product.imageUrl, null, contentScale = ContentScale.Fit,
                    modifier = Modifier.size(200.dp))
            }
            Column(Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Text(product.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text(product.weight, fontSize = 13.sp, color = TextHint)
                    }
                    QtyStepper(qty, { if (qty > 1) qty-- }, { qty++ })
                }
                Spacer(Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (product.originalPrice > 0) {
                        Text("$${product.originalPrice}", fontSize = 13.sp, color = TextHint,
                            style = androidx.compose.ui.text.TextStyle(
                                textDecoration = androidx.compose.ui.text.style.TextDecoration.LineThrough))
                        Spacer(Modifier.width(8.dp))
                    }
                    Text("$${"%.0f".format(product.price)}", fontSize = 22.sp,
                        fontWeight = FontWeight.ExtraBold, color = Green500)
                }
                Spacer(Modifier.height(12.dp))
                Text(product.description, fontSize = 14.sp, color = TextGray, lineHeight = 22.sp)
                Spacer(Modifier.height(16.dp))
                Divider(color = DividerGray)
                Spacer(Modifier.height(12.dp))
                Text("Review", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                Spacer(Modifier.height(8.dp))
                StarRating(product.rating, product.reviews)
                Spacer(Modifier.height(8.dp))
                Text("${product.reviews} verified ratings", fontSize = 12.sp, color = TextHint)
            }
        }
        // Bottom buy bar
        Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(Modifier.size(50.dp).clip(RoundedCornerShape(12.dp))
                .border(1.dp, BorderGray, RoundedCornerShape(12.dp))
                .clickable { onAddToCart() }, Alignment.Center) {
                Icon(Icons.Outlined.ShoppingCart, null, tint = Green500, modifier = Modifier.size(24.dp))
            }
            Box(Modifier.weight(1f)) { GreenButton("Buy Now", onAddToCart) }
        }
    }
}

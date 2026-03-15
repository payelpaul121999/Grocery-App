package com.droid.groceryapp.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*
import kotlinx.coroutines.delay

// ── Splash 1 – white logo ─────────────────────────────────────────
@Composable
fun SplashScreen1(onNext: () -> Unit) {
    var vis by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { vis = true; delay(1800); onNext() }
    Box(Modifier.fillMaxSize().background(White), Alignment.Center) {
        AnimatedVisibility(vis, enter = fadeIn(tween(700)) + scaleIn(tween(700))) {
            GroceryLogo()
        }
    }
}

// ── Splash 2 – green background ───────────────────────────────────
@Composable
fun SplashScreen2(onNext: () -> Unit) {
    var vis by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { vis = true; delay(1800); onNext() }
    Box(Modifier.fillMaxSize().background(Green500), Alignment.Center) {
        AnimatedVisibility(vis, enter = fadeIn(tween(700)) + scaleIn(tween(700))) {
            GroceryLogo(dark = true)
        }
    }
}

// ── Onboarding ────────────────────────────────────────────────────
private data class OPage(val img: String, val title: String, val sub: String)
private val pages = listOf(
    OPage("https://images.unsplash.com/photo-1542838132-92c53300491e?w=700&q=80",
        "Browse all the category",
        "In a house where there are at all things, in such a house one will be able to continue now."),
    OPage("https://images.unsplash.com/photo-1607082348824-0a96f2a4b9da?w=700&q=80",
        "Amazing Discounts & Offers",
        "In a house where there are at all things, in such a house one will continue now."),
    OPage("https://images.unsplash.com/photo-1600880292089-90a7e086ee0c?w=700&q=80",
        "Delivery in 30 Min",
        "In a house where there are at all things, in such a house one will continue now."),
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onContinue: () -> Unit) {
    val pager = rememberPagerState { pages.size }
    Column(Modifier.fillMaxSize().background(White)) {
        HorizontalPager(pager, Modifier.weight(1f)) { idx ->
            val p = pages[idx]
            Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center) {
                AsyncImage(p.img, null, contentScale = ContentScale.Fit,
                    modifier = Modifier.size(260.dp).clip(CircleShape).background(Green50))
                Spacer(Modifier.height(32.dp))
                Text(p.title, fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                Spacer(Modifier.height(12.dp))
                Text(p.sub, fontSize = 14.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 22.sp)
            }
        }
        // dots + next button
        Row(Modifier.fillMaxWidth().padding(horizontal = 24.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Row {
                repeat(pages.size) { i ->
                    val sel = i == pager.currentPage
                    Box(Modifier.padding(end = 6.dp)
                        .size(if (sel) 20.dp else 8.dp, 8.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(if (sel) Green500 else Green100))
                }
            }
            GreenIconButton(androidx.compose.material.icons.Icons.Filled.ArrowForward) { onContinue() }
        }
        Spacer(Modifier.height(24.dp))
    }
}

// ── Welcome Screen (with food background) ─────────────────────────
@Composable
fun WelcomeScreen(onEmail: () -> Unit, onCreate: () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        AsyncImage(
            "https://images.unsplash.com/photo-1543362906-acfc16c67564?w=700&q=80",
            null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
        Box(Modifier.fillMaxSize().background(Overlay))
        Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.SpaceBetween) {
            Spacer(Modifier.height(40.dp))
            Column {
                Text("Welcome to our", fontSize = 22.sp, color = White, fontWeight = FontWeight.Normal)
                Text("E-Grocery", fontSize = 28.sp, color = Green500, fontWeight = FontWeight.ExtraBold)
            }
            Spacer(Modifier.weight(1f))
            Column {
                GreenButton("Continue with Email or Phone", onEmail)
                Spacer(Modifier.height(12.dp))
                GreenButton("Create an account", onCreate, outline = true)
                Spacer(Modifier.height(24.dp))
            }
        }
    }
}

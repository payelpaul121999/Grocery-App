package com.egrocery.app.ui.components

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.egrocery.app.model.Screen
import com.egrocery.app.ui.theme.*

// ── Gradient ──────────────────────────────────────────────────────
val greenGrad = Brush.verticalGradient(listOf(Green500, Green700))
val greenH    = Brush.horizontalGradient(listOf(Green500, Green600))

// ── App Logo ──────────────────────────────────────────────────────
@Composable
fun GroceryLogo(modifier: Modifier = Modifier, dark: Boolean = false) {
    Row(modifier, verticalAlignment = Alignment.CenterVertically) {
        Icon(Icons.Outlined.ShoppingCart, null,
            tint = if (dark) White else Green500,
            modifier = Modifier.size(28.dp))
        Spacer(Modifier.width(8.dp))
        Column {
            Text("eGrocery",
                fontSize = 20.sp, fontWeight = FontWeight.Bold,
                color = if (dark) White else Green500)
            Text("your daily needs",
                fontSize = 10.sp, color = if (dark) White.copy(.7f) else TextGray)
        }
    }
}

// ── Green button ──────────────────────────────────────────────────
@Composable
fun GreenButton(
    text    : String,
    onClick : () -> Unit,
    modifier: Modifier    = Modifier,
    enabled : Boolean     = true,
    icon    : ImageVector? = null,
    outline : Boolean     = false,
) {
    if (outline) {
        OutlinedButton(onClick, modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.5.dp, Green500),
            enabled = enabled) {
            if (icon != null) { Icon(icon, null, tint = Green500, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)) }
            Text(text, color = Green500, fontWeight = FontWeight.SemiBold)
        }
    } else {
        Button(onClick, modifier.fillMaxWidth().height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Green500),
            enabled = enabled) {
            if (icon != null) { Icon(icon, null, tint = White, modifier = Modifier.size(18.dp)); Spacer(Modifier.width(6.dp)) }
            Text(text, color = White, fontWeight = FontWeight.SemiBold)
        }
    }
}

// ── Round green icon button ───────────────────────────────────────
@Composable
fun GreenIconButton(icon: ImageVector, size: Dp = 44.dp, onClick: () -> Unit) {
    Box(
        Modifier.size(size).clip(CircleShape).background(Green500).clickable(onClick = onClick),
        Alignment.Center
    ) { Icon(icon, null, tint = White, modifier = Modifier.size(size * .48f)) }
}

// ── Text field ────────────────────────────────────────────────────
@Composable
fun GroceryTextField(
    value        : String,
    onValueChange: (String) -> Unit,
    placeholder  : String,
    modifier     : Modifier     = Modifier,
    keyboardType : KeyboardType = KeyboardType.Text,
    imeAction    : ImeAction    = ImeAction.Next,
    leadingIcon  : ImageVector? = null,
    isPassword   : Boolean      = false,
    label        : String       = "",
) {
    var show by remember { mutableStateOf(false) }
    Column(modifier) {
        if (label.isNotEmpty()) {
            Text(label, fontSize = 13.sp, fontWeight = FontWeight.Medium, color = TextDark,
                modifier = Modifier.padding(bottom = 4.dp))
        }
        OutlinedTextField(
            value = value, onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = TextHint, fontSize = 14.sp) },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor   = BorderGray,
                focusedBorderColor     = Green500,
                unfocusedContainerColor= InputBg,
                focusedContainerColor  = White,
            ),
            singleLine      = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
            visualTransformation = if (isPassword && !show) PasswordVisualTransformation() else VisualTransformation.None,
            leadingIcon  = leadingIcon?.let { { Icon(it, null, tint = TextHint, modifier = Modifier.size(20.dp)) } },
            trailingIcon = if (isPassword) {
                { IconButton({ show = !show }) {
                    Icon(if (show) Icons.Filled.Visibility else Icons.Filled.VisibilityOff, null, tint = TextHint)
                }}
            } else null
        )
    }
}

// ── Back-arrow top bar ────────────────────────────────────────────
@Composable
fun TopBar(
    title  : String = "",
    onBack : () -> Unit = {},
    showBack: Boolean = true,
    end    : @Composable RowScope.() -> Unit = {},
) {
    Row(
        Modifier.fillMaxWidth().statusBarsPadding().padding(horizontal = 8.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (showBack) {
            IconButton(onBack) {
                Icon(Icons.Filled.ArrowBackIosNew, null, tint = TextDark, modifier = Modifier.size(18.dp))
            }
        } else Spacer(Modifier.width(48.dp))
        Text(title, fontWeight = FontWeight.Bold, fontSize = 16.sp, modifier = Modifier.weight(1f),
            textAlign = if (showBack) TextAlign.Start else TextAlign.Center)
        end()
    }
}

// ── Quantity stepper ──────────────────────────────────────────────
@Composable
fun QtyStepper(qty: Int, onMinus: () -> Unit, onPlus: () -> Unit, compact: Boolean = false) {
    val btnSize = if (compact) 26.dp else 32.dp
    val txtSize = if (compact) 13.sp else 15.sp
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.size(btnSize).clip(CircleShape)
            .background(Green100).clickable(onClick = onMinus),
            Alignment.Center) {
            Icon(Icons.Filled.Remove, null, tint = Green500, modifier = Modifier.size(btnSize * .55f))
        }
        Text("$qty", fontSize = txtSize, fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = if (compact) 8.dp else 12.dp))
        Box(Modifier.size(btnSize).clip(CircleShape)
            .background(Green500).clickable(onClick = onPlus),
            Alignment.Center) {
            Icon(Icons.Filled.Add, null, tint = White, modifier = Modifier.size(btnSize * .55f))
        }
    }
}

// ── Star rating ───────────────────────────────────────────────────
@Composable
fun StarRating(rating: Float, reviews: Int = 0, compact: Boolean = false) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        val full = rating.toInt()
        val half = (rating - full) >= 0.5f
        repeat(5) { i ->
            Icon(
                when {
                    i < full -> Icons.Filled.Star
                    i == full && half -> Icons.Filled.StarHalf
                    else -> Icons.Outlined.StarBorder
                },
                null, tint = StarYellow,
                modifier = Modifier.size(if (compact) 12.dp else 16.dp)
            )
        }
        if (reviews > 0 && !compact) {
            Spacer(Modifier.width(4.dp))
            Text("($reviews)", fontSize = 11.sp, color = TextHint)
        }
    }
}

// ── Bottom navigation ─────────────────────────────────────────────
private data class BNItem(val label: String, val route: String, val icon: ImageVector, val selIcon: ImageVector)
private val bnItems = listOf(
    BNItem("Home",    Screen.Home.route,    Icons.Outlined.Home,           Icons.Filled.Home),
    BNItem("Search",  "search",             Icons.Outlined.Search,         Icons.Filled.Search),
    BNItem("Cart",    Screen.Cart.route,    Icons.Outlined.ShoppingCart,   Icons.Filled.ShoppingCart),
    BNItem("Wishlist",Screen.Wishlist.route,Icons.Outlined.FavoriteBorder, Icons.Filled.Favorite),
    BNItem("Profile", Screen.Profile.route, Icons.Outlined.PersonOutline,  Icons.Filled.Person),
)

@Composable
fun BottomNav(current: String, onNav: (String) -> Unit, cartCount: Int = 0) {
    NavigationBar(containerColor = White, tonalElevation = 8.dp) {
        bnItems.forEach { item ->
            val sel = current == item.route
            NavigationBarItem(
                selected = sel,
                onClick  = { onNav(item.route) },
                icon     = {
                    Box {
                        Icon(if (sel) item.selIcon else item.icon, item.label,
                            tint = if (sel) Green500 else TextHint)
                        if (item.route == Screen.Cart.route && cartCount > 0) {
                            Box(Modifier.size(16.dp).clip(CircleShape).background(BadgeRed)
                                .align(Alignment.TopEnd),
                                contentAlignment = Alignment.Center) {
                                Text("$cartCount", fontSize = 9.sp, color = White, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                },
                label    = { Text(item.label, fontSize = 10.sp, color = if (sel) Green500 else TextHint) },
                colors   = NavigationBarItemDefaults.colors(indicatorColor = Green100)
            )
        }
    }
}

// ── Main scaffold ─────────────────────────────────────────────────
@Composable
fun MainScaffold(
    current  : String,
    onNav    : (String) -> Unit,
    cartCount: Int = 0,
    content  : @Composable (PaddingValues) -> Unit,
) {
    Scaffold(
        bottomBar      = { BottomNav(current, onNav, cartCount) },
        containerColor = White,
    ) { content(it) }
}

// ── Product card (grid) ───────────────────────────────────────────
@Composable
fun ProductCard(
    name    : String,
    price   : Double,
    unit    : String,
    imageUrl: String,
    isNew   : Boolean = false,
    onAdd   : () -> Unit = {},
    onClick : () -> Unit = {},
) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape    = RoundedCornerShape(16.dp),
        colors   = CardDefaults.cardColors(containerColor = White),
        elevation= CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(10.dp)) {
            Box(Modifier.fillMaxWidth().height(100.dp)) {
                coil.compose.AsyncImage(
                    model = imageUrl, contentDescription = name,
                    contentScale = androidx.compose.ui.layout.ContentScale.Fit,
                    modifier = Modifier.fillMaxSize()
                )
                if (isNew) {
                    Box(Modifier.align(Alignment.TopStart)
                        .clip(RoundedCornerShape(6.dp)).background(GreenAccent)
                        .padding(horizontal = 6.dp, vertical = 2.dp)) {
                        Text("New", fontSize = 9.sp, color = White, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Spacer(Modifier.height(8.dp))
            Text(name, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
            Text(unit, fontSize = 11.sp, color = TextHint)
            Spacer(Modifier.height(6.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("$${"%.0f".format(price)}", fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Green500)
                Box(Modifier.size(28.dp).clip(CircleShape).background(Green500).clickable(onClick = onAdd),
                    Alignment.Center) {
                    Icon(Icons.Filled.Add, null, tint = White, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

// ── Bundle card ───────────────────────────────────────────────────
@Composable
fun BundleCard(
    name    : String,
    price   : Double,
    imageUrl: String,
    size    : String = "",
    onClick : () -> Unit = {},
) {
    Card(
        Modifier.width(160.dp).clickable(onClick = onClick),
        shape     = RoundedCornerShape(16.dp),
        colors    = CardDefaults.cardColors(containerColor = White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            coil.compose.AsyncImage(
                model = imageUrl, contentDescription = name,
                contentScale = androidx.compose.ui.layout.ContentScale.Fit,
                modifier = Modifier.size(90.dp)
            )
            Spacer(Modifier.height(6.dp))
            Text(name, fontSize = 12.sp, fontWeight = FontWeight.SemiBold, textAlign = TextAlign.Center)
            if (size.isNotEmpty()) Text(size, fontSize = 10.sp, color = TextHint)
            Spacer(Modifier.height(4.dp))
            Text("$${"%.0f".format(price)}", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Green500)
        }
    }
}

// ── Section header ────────────────────────────────────────────────
@Composable
fun SectionHeader(title: String, onViewAll: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically) {
        Text(title, fontSize = 16.sp, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
        Text("View All", fontSize = 13.sp, color = Green500, fontWeight = FontWeight.Medium,
            modifier = Modifier.clickable(onClick = onViewAll))
    }
}

// ── Coupon input ──────────────────────────────────────────────────
@Composable
fun CouponRow(coupon: String, onCouponChange: (String) -> Unit, onApply: () -> Unit) {
    Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        OutlinedTextField(
            value = coupon, onValueChange = onCouponChange,
            placeholder = { Text("Enter Voucher Code", color = TextHint, fontSize = 13.sp) },
            modifier = Modifier.weight(1f).height(48.dp),
            shape    = RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp),
            colors   = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = BorderGray, focusedBorderColor = Green500),
            singleLine = true,
        )
        Box(
            Modifier.height(48.dp).clip(RoundedCornerShape(topEnd = 10.dp, bottomEnd = 10.dp))
                .background(Green500).clickable(onClick = onApply).padding(horizontal = 16.dp),
            Alignment.Center
        ) { Text("Apply", color = White, fontSize = 13.sp, fontWeight = FontWeight.SemiBold) }
    }
}

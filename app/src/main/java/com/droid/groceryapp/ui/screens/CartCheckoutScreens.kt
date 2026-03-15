package com.droid.groceryapp.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import coil.compose.AsyncImage
import com.egrocery.app.model.*
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*

// ── Cart ──────────────────────────────────────────────────────────
@Composable
fun CartScreen(
    items    : List<CartItem>,
    onBack   : () -> Unit,
    onNavigate: (String) -> Unit,
    onCheckout: () -> Unit,
    onQtyChange: (String, Int) -> Unit,
) {
    if (items.isEmpty()) { EmptyCartScreen(onBack) { onNavigate(Screen.Home.route) }; return }

    var coupon   by remember { mutableStateOf("") }
    val subTotal  = items.sumOf { it.product.price * it.quantity }
    val weight    = items.sumOf { it.quantity } * 0.5
    val discount  = 10.20
    val total     = subTotal - discount

    MainScaffold(Screen.Cart.route, onNavigate, items.size) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(White)) {
            TopBar("Cart Page", onBack, showBack = true)
            LazyColumn(Modifier.weight(1f), contentPadding = PaddingValues(horizontal = 16.dp)) {
                items(items, key = { it.product.id }) { ci ->
                    CartRow(ci,
                        onMinus = { onQtyChange(ci.product.id, ci.quantity - 1) },
                        onPlus  = { onQtyChange(ci.product.id, ci.quantity + 1) },
                        onDelete= { onQtyChange(ci.product.id, 0) }
                    )
                }
                item { Spacer(Modifier.height(12.dp)) }
                item { CouponRow(coupon, { coupon = it }) {} }
                item {
                    Spacer(Modifier.height(16.dp))
                    Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp))
                        .background(Green50).padding(16.dp)) {
                        SummaryRow("Sub Total", "$${"%.2f".format(subTotal)}")
                        SummaryRow("Weight",    "${"%.1f".format(weight)} kg")
                        SummaryRow("Price",     "$${"%.2f".format(subTotal)}")
                        SummaryRow("Discount",  "$10.20", isDiscount = true)
                        Divider(Modifier.padding(vertical = 8.dp), color = DividerGray)
                        SummaryRow("Total Price", "$${"%.2f".format(total)}", isBold = true)
                    }
                    Spacer(Modifier.height(16.dp))
                }
            }
            Column(Modifier.padding(16.dp)) { GreenButton("Checkout", onCheckout) }
        }
    }
}

@Composable
private fun CartRow(ci: CartItem, onMinus: () -> Unit, onPlus: () -> Unit, onDelete: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(ci.product.imageUrl, null, contentScale = ContentScale.Fit,
            modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp)).background(Green50))
        Spacer(Modifier.width(12.dp))
        Column(Modifier.weight(1f)) {
            Text(ci.product.name, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
            Text(ci.product.unit, fontSize = 12.sp, color = TextHint)
            Spacer(Modifier.height(6.dp))
            QtyStepper(ci.quantity, onMinus, onPlus, compact = true)
        }
        Column(horizontalAlignment = Alignment.End) {
            IconButton(onDelete, Modifier.size(28.dp)) {
                Icon(Icons.Filled.Delete, null, tint = BadgeRed, modifier = Modifier.size(18.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text("$${"%.0f".format(ci.product.price * ci.quantity)}",
                fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Green500)
        }
    }
    Divider(color = DividerGray)
}

@Composable
private fun SummaryRow(label: String, value: String, isBold: Boolean = false, isDiscount: Boolean = false) {
    Row(Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Text(label, fontSize = 13.sp, color = if (isBold) TextDark else TextGray,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal, modifier = Modifier.weight(1f))
        Text(value, fontSize = 13.sp, color = if (isDiscount) BadgeRed else if (isBold) Green500 else TextDark,
            fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal)
    }
}

// ── Empty Cart ────────────────────────────────────────────────────
@Composable
fun EmptyCartScreen(onBack: () -> Unit, onBrowse: () -> Unit) {
    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Empty Cart", onBack)
        Box(Modifier.fillMaxSize(), Alignment.Center) {
            Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.size(140.dp).clip(CircleShape).background(Green50), Alignment.Center) {
                    Icon(Icons.Outlined.ShoppingCart, null, tint = Green500, modifier = Modifier.size(72.dp))
                }
                Spacer(Modifier.height(24.dp))
                Text("Your Cart is Empty", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(8.dp))
                Text("Sorry, you haven no product in your wishlist.",
                    fontSize = 13.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 20.sp)
                Spacer(Modifier.height(28.dp))
                GreenButton("Start adding", onBrowse)
            }
        }
    }
}

// ── Checkout ──────────────────────────────────────────────────────
@Composable
fun CheckoutScreen(onBack: () -> Unit, onPay: () -> Unit) {
    var selAddr    by remember { mutableIntStateOf(0) }
    var selPayment by remember { mutableStateOf("Cash") }

    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Checkout", onBack)
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(horizontal = 16.dp)) {

            // Delivery address
            Text("Select Delivery address", fontWeight = FontWeight.SemiBold, fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 10.dp))
            Samples.addresses.forEachIndexed { i, addr ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 6.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.5.dp, if (selAddr == i) Green500 else BorderGray, RoundedCornerShape(14.dp))
                        .background(if (selAddr == i) Green50 else White)
                        .clickable { selAddr = i }.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selAddr == i, { selAddr = i },
                        colors = RadioButtonDefaults.colors(selectedColor = Green500))
                    Spacer(Modifier.width(10.dp))
                    Column {
                        Text(addr.label, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        Text(addr.street, fontSize = 12.sp, color = TextGray)
                        Text(addr.city,   fontSize = 12.sp, color = TextGray)
                    }
                }
            }
            Text("Add New", color = Green500, fontSize = 13.sp, fontWeight = FontWeight.Medium,
                modifier = Modifier.padding(vertical = 8.dp))

            Divider(color = DividerGray, modifier = Modifier.padding(vertical = 8.dp))

            // Payment method
            Text("Select your payment system", fontWeight = FontWeight.SemiBold, fontSize = 14.sp,
                modifier = Modifier.padding(bottom = 10.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                listOf("Cash", "Bkash", "PayPal", "CreditCard").forEach { m ->
                    val sel = selPayment == m
                    Box(
                        Modifier.clip(RoundedCornerShape(10.dp))
                            .border(1.5.dp, if (sel) Green500 else BorderGray, RoundedCornerShape(10.dp))
                            .background(if (sel) Green50 else White)
                            .clickable { selPayment = m }
                            .padding(horizontal = 12.dp, vertical = 8.dp)
                    ) { Text(m, fontSize = 12.sp, color = if (sel) Green500 else TextGray,
                        fontWeight = if (sel) FontWeight.SemiBold else FontWeight.Normal) }
                }
            }

            Divider(color = DividerGray, modifier = Modifier.padding(vertical = 12.dp))
            Text("Promo Code", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Spacer(Modifier.height(6.dp))
            var coupon by remember { mutableStateOf("") }
            CouponRow(coupon, { coupon = it }) {}

            Divider(color = DividerGray, modifier = Modifier.padding(vertical = 12.dp))
            Text("Family Reference", fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
            Spacer(Modifier.height(8.dp))
            OutlinedTextField("", {}, placeholder = { Text("Card Number", color = TextHint) },
                modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp),
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = BorderGray, focusedBorderColor = Green500),
                singleLine = true)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField("", {}, placeholder = { Text("Expiry", color = TextHint) },
                    modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = BorderGray, focusedBorderColor = Green500),
                    singleLine = true)
                OutlinedTextField("", {}, placeholder = { Text("CVV", color = TextHint) },
                    modifier = Modifier.weight(1f), shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = BorderGray, focusedBorderColor = Green500),
                    singleLine = true)
            }
            Spacer(Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                var remember by remember { mutableStateOf(true) }
                Switch(remember, { remember = it },
                    colors = SwitchDefaults.colors(checkedThumbColor = White, checkedTrackColor = Green500))
                Spacer(Modifier.width(10.dp))
                Text("Remember My Card Details", fontSize = 13.sp, color = TextGray)
            }
        }
        Column(Modifier.padding(16.dp)) { GreenButton("Pay Now", onPay) }
    }
}

// ── Order Placed ──────────────────────────────────────────────────
@Composable
fun OrderSuccessScreen(onContinue: () -> Unit, onTrack: () -> Unit) {
    Box(Modifier.fillMaxSize().background(White), Alignment.Center) {
        Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(130.dp).clip(CircleShape).background(Green50), Alignment.Center) {
                Icon(Icons.Filled.CheckCircle, null, tint = Green500, modifier = Modifier.size(72.dp))
            }
            Spacer(Modifier.height(24.dp))
            Text("Order Placed Successfully", fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(10.dp))
            Text("Hello there. Your order has been placed successfully. Please check your order.",
                fontSize = 13.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 22.sp)
            Spacer(Modifier.height(28.dp))
            GreenButton("Continue", onContinue)
            Spacer(Modifier.height(12.dp))
            GreenButton("Track Order", onTrack, outline = true)
        }
    }
}

// ── Order Failed ──────────────────────────────────────────────────
@Composable
fun OrderFailedScreen(onRetry: () -> Unit) {
    Box(Modifier.fillMaxSize().background(White), Alignment.Center) {
        Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(130.dp).clip(CircleShape).background(Color(0xFFFFF0F0)), Alignment.Center) {
                Icon(Icons.Outlined.Cancel, null, tint = BadgeRed, modifier = Modifier.size(72.dp))
            }
            Spacer(Modifier.height(24.dp))
            Text("Sorry, Order has Failed", fontSize = 22.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Spacer(Modifier.height(10.dp))
            Text("Something went wrong. Please try again to continue your order.",
                fontSize = 13.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 22.sp)
            Spacer(Modifier.height(28.dp))
            GreenButton("Try Again", onRetry)
        }
    }
}

// ── Wishlist / Favourite list ─────────────────────────────────────
@Composable
fun WishlistScreen(onBack: () -> Unit, onNavigate: (String) -> Unit) {
    // demo: wishlist shows the "My Favorite List" from the design
    val favItems = Samples.products.take(5)

    MainScaffold(Screen.Wishlist.route, onNavigate) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).background(White)) {
            TopBar("My Favorite List", onBack)
            if (favItems.isEmpty()) {
                EmptyWishlistContent(onBrowse = { onNavigate(Screen.Home.route) })
            } else {
                LazyColumn(contentPadding = PaddingValues(horizontal = 16.dp)) {
                    items(favItems) { p ->
                        Row(
                            Modifier.fillMaxWidth().padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            AsyncImage(p.imageUrl, null, contentScale = ContentScale.Fit,
                                modifier = Modifier.size(60.dp).clip(RoundedCornerShape(10.dp)).background(Green50))
                            Spacer(Modifier.width(12.dp))
                            Column(Modifier.weight(1f)) {
                                Text(p.name, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                                Text(p.unit, fontSize = 12.sp, color = TextHint)
                                Text("$${"%.0f".format(p.price)}", fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold, color = Green500)
                            }
                            IconButton({}) {
                                Icon(Icons.Outlined.Delete, null, tint = BadgeRed, modifier = Modifier.size(20.dp))
                            }
                        }
                        Divider(color = DividerGray)
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyWishlistContent(onBrowse: () -> Unit) {
    Box(Modifier.fillMaxSize(), Alignment.Center) {
        Column(Modifier.padding(32.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(130.dp).clip(CircleShape).background(Green50), Alignment.Center) {
                Icon(Icons.Outlined.FavoriteBorder, null, tint = Green500, modifier = Modifier.size(70.dp))
            }
            Spacer(Modifier.height(20.dp))
            Text("Oops!", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Go to your wishlist and add your favourite product items.",
                fontSize = 13.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 20.sp)
            Spacer(Modifier.height(28.dp))
            GreenButton("Start adding", onBrowse)
        }
    }
}

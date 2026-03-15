package com.droid.groceryapp.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import com.egrocery.app.model.Screen
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*

@Composable
fun ProfileScreen(onNavigate: (String) -> Unit, onLogout: () -> Unit) {
    MainScaffold(Screen.Profile.route, onNavigate) { padding ->
        Column(
            Modifier.fillMaxSize().padding(padding).background(White)
                .verticalScroll(rememberScrollState())
        ) {
            Spacer(Modifier.height(20.dp))
            // Avatar
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box {
                    Box(
                        Modifier.size(90.dp).clip(CircleShape).background(Green100),
                        Alignment.Center
                    ) { Icon(Icons.Filled.Person, null, tint = Green500, modifier = Modifier.size(50.dp)) }
                    Box(
                        Modifier.size(28.dp).clip(CircleShape).background(Green500)
                            .align(Alignment.BottomEnd),
                        Alignment.Center
                    ) { Icon(Icons.Filled.Edit, null, tint = White, modifier = Modifier.size(14.dp)) }
                }
                Spacer(Modifier.height(12.dp))
                Text("John Santos", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text("+880 175 000 000", fontSize = 13.sp, color = TextGray)
            }

            Spacer(Modifier.height(24.dp))

            // Stats row
            Row(
                Modifier.fillMaxWidth().padding(horizontal = 20.dp)
                    .clip(RoundedCornerShape(16.dp)).background(Green50).padding(16.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                ProfileStat("12", "Orders")
                Divider(Modifier.height(36.dp), color = DividerGray)
                ProfileStat("5", "Pending")
                Divider(Modifier.height(36.dp), color = DividerGray)
                ProfileStat("8", "Delivered")
            }

            Spacer(Modifier.height(24.dp))

            // Menu items
            listOf(
                Triple(Icons.Outlined.ShoppingBag,  "My Orders",        Screen.Cart.route),
                Triple(Icons.Outlined.FavoriteBorder,"Wishlist",         Screen.Wishlist.route),
                Triple(Icons.Outlined.LocationOn,    "My Addresses",     ""),
                Triple(Icons.Outlined.CreditCard,    "Payment Methods",  Screen.Checkout.route),
                Triple(Icons.Outlined.Notifications, "Notifications",    ""),
                Triple(Icons.Outlined.HelpOutline,   "Help & Support",   ""),
                Triple(Icons.Outlined.Settings,      "Settings",         ""),
            ).forEach { (icon, label, route) ->
                ProfileMenuRow(icon, label) {
                    if (route.isNotEmpty()) onNavigate(route)
                }
            }

            Spacer(Modifier.height(16.dp))
            Column(Modifier.padding(horizontal = 20.dp)) {
                GreenButton("Log Out", onLogout, outline = true,
                    icon = Icons.Filled.Logout)
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun ProfileStat(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Green500)
        Text(label, fontSize = 12.sp, color = TextGray)
    }
}

@Composable
private fun ProfileMenuRow(icon: ImageVector, label: String, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(Green50),
            Alignment.Center
        ) { Icon(icon, null, tint = Green500, modifier = Modifier.size(20.dp)) }
        Spacer(Modifier.width(14.dp))
        Text(label, fontSize = 15.sp, modifier = Modifier.weight(1f))
        Icon(Icons.Filled.ChevronRight, null, tint = TextHint)
    }
    Divider(Modifier.padding(start = 74.dp), color = DividerGray)
}

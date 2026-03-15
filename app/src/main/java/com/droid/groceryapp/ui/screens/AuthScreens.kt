package com.egrocery.app.ui.screens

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
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import com.egrocery.app.ui.components.*
import com.egrocery.app.ui.theme.*

// ── Login ─────────────────────────────────────────────────────────
@Composable
fun LoginScreen(onLogin: () -> Unit, onSignUp: () -> Unit, onForgot: () -> Unit) {
    var phone by remember { mutableStateOf("+8801750000") }
    var pass  by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(White).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(60.dp))
        Column(Modifier.padding(horizontal = 24.dp)) {
            GroceryLogo()
            Spacer(Modifier.height(8.dp))
            Text("Welcome to our\nE-Grocery", fontSize = 22.sp, fontWeight = FontWeight.Bold,
                lineHeight = 30.sp, color = TextDark)
            Spacer(Modifier.height(28.dp))
            GroceryTextField(phone, { phone = it }, "+8801750000", label = "Phone Number",
                keyboardType = KeyboardType.Phone)
            Spacer(Modifier.height(12.dp))
            GroceryTextField(pass, { pass = it }, "Password", label = "Password", isPassword = true)
            Spacer(Modifier.height(8.dp))
            Text("Forgot Password?", color = Green500, fontSize = 13.sp, fontWeight = FontWeight.Medium,
                modifier = Modifier.align(Alignment.End).clickable(onClick = onForgot))
            Spacer(Modifier.height(22.dp))
            GreenButton("Log In", onLogin)
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Don't Have Account? ", color = TextGray, fontSize = 13.sp)
                Text("Sign up", color = Green500, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onSignUp))
            }
            Spacer(Modifier.height(28.dp))
        }
    }
}

// ── Login with validation states ──────────────────────────────────
@Composable
fun LoginWithArrowScreen(onLogin: () -> Unit, onSignUp: () -> Unit, onForgot: () -> Unit) {
    var phone by remember { mutableStateOf("+8801750000") }
    var pass  by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(White).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(60.dp))
        Column(Modifier.padding(horizontal = 24.dp)) {
            Text("Welcome Back to\nour grocery shop", fontSize = 22.sp, fontWeight = FontWeight.Bold,
                lineHeight = 30.sp)
            Spacer(Modifier.height(28.dp))
            GroceryTextField(phone, { phone = it }, "+8801750000", label = "Phone Number",
                keyboardType = KeyboardType.Phone)
            Spacer(Modifier.height(12.dp))
            GroceryTextField(pass, { pass = it }, "Password", label = "Password", isPassword = true)
            Spacer(Modifier.height(8.dp))
            Text("Forgot Password?", color = Green500, fontSize = 13.sp,
                modifier = Modifier.align(Alignment.End).clickable(onClick = onForgot))
            Spacer(Modifier.height(22.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Log In", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                GreenIconButton(Icons.Filled.ArrowForward) { onLogin() }
            }
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Don't Have Account? ", color = TextGray, fontSize = 13.sp)
                Text("Sign up", color = Green500, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onSignUp))
            }
        }
    }
}

// ── Sign Up ───────────────────────────────────────────────────────
@Composable
fun SignUpScreen(onSignUp: () -> Unit, onLogin: () -> Unit) {
    var name  by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var pass  by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().background(White).verticalScroll(rememberScrollState())) {
        Spacer(Modifier.height(40.dp))
        Column(Modifier.padding(horizontal = 24.dp)) {
            Text("Welcome to our\ngrocery shop", fontSize = 22.sp, fontWeight = FontWeight.Bold, lineHeight = 30.sp)
            Spacer(Modifier.height(24.dp))
            GroceryTextField(name,  { name  = it }, "Joe Santos",    label = "Full Name")
            Spacer(Modifier.height(12.dp))
            GroceryTextField(phone, { phone = it }, "+8801750000",   label = "Phone Number", keyboardType = KeyboardType.Phone)
            Spacer(Modifier.height(12.dp))
            GroceryTextField(pass,  { pass  = it }, "***",           label = "Password", isPassword = true)
            Spacer(Modifier.height(24.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically) {
                Text("Sign Up", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                GreenIconButton(Icons.Filled.ArrowForward) { onSignUp() }
            }
            Spacer(Modifier.height(20.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Text("Already Have Account? ", color = TextGray, fontSize = 13.sp)
                Text("Login", color = Green500, fontSize = 13.sp, fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.clickable(onClick = onLogin))
            }
        }
    }
}

// ── OTP Screen ────────────────────────────────────────────────────
@Composable
fun OtpScreen(onVerify: () -> Unit, onResend: () -> Unit) {
    val digits = remember { mutableStateListOf("0", "7", "1", "0") }

    Column(Modifier.fillMaxSize().background(White).padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Spacer(Modifier.height(60.dp))
        // mailbox illustration
        Box(Modifier.size(120.dp).clip(CircleShape).background(Green50),
            Alignment.Center) {
            Icon(Icons.Outlined.MarkEmailRead, null, tint = Green500, modifier = Modifier.size(64.dp))
        }
        Spacer(Modifier.height(28.dp))
        Text("Enter Your 4 digit code", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Text("Find you can't get code? Resend", fontSize = 13.sp, color = TextGray)
        Spacer(Modifier.height(28.dp))
        // OTP boxes
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            digits.forEachIndexed { i, d ->
                Box(
                    Modifier.size(56.dp).clip(RoundedCornerShape(12.dp))
                        .background(Green50)
                        .border(2.dp, if (d.isNotEmpty()) Green500 else BorderGray, RoundedCornerShape(12.dp)),
                    Alignment.Center
                ) { Text(d, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextDark) }
            }
        }
        Spacer(Modifier.height(32.dp))
        GreenButton("Verify", onVerify)
    }
}

// ── Verified ──────────────────────────────────────────────────────
@Composable
fun VerifiedScreen(onBrowse: () -> Unit) {
    Column(Modifier.fillMaxSize().background(White).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center) {

        Box(Modifier.size(120.dp).clip(CircleShape).background(Green50), Alignment.Center) {
            Icon(Icons.Filled.CheckCircle, null, tint = Green500, modifier = Modifier.size(64.dp))
        }
        Spacer(Modifier.height(24.dp))
        Text("Verified!", fontSize = 26.sp, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(10.dp))
        Text("Your account has been successfully\nverified the account.",
            fontSize = 14.sp, color = TextGray, textAlign = TextAlign.Center, lineHeight = 22.sp)
        Spacer(Modifier.height(32.dp))
        GreenButton("Browse Home", onBrowse)
    }
}

// ── Forgot Password ───────────────────────────────────────────────
@Composable
fun ForgotPasswordScreen(onSend: () -> Unit, onBack: () -> Unit) {
    var phone by remember { mutableStateOf("+8801750000") }
    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("Forgot Password", onBack)
        Column(Modifier.padding(24.dp)) {
            Text("Reset your password", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(8.dp))
            Text("Please enter your number. We will send a code to your phone to reset your password.",
                fontSize = 13.sp, color = TextGray, lineHeight = 20.sp)
            Spacer(Modifier.height(24.dp))
            GroceryTextField(phone, { phone = it }, "+8801750000", label = "Phone Number",
                keyboardType = KeyboardType.Phone)
            Spacer(Modifier.height(24.dp))
            GreenButton("Send Me Link", onSend)
        }
    }
}

// ── New Password ──────────────────────────────────────────────────
@Composable
fun NewPasswordScreen(onDone: () -> Unit, onBack: () -> Unit) {
    var pass by remember { mutableStateOf("") }
    var conf by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize().background(White)) {
        TopBar("New Password", onBack)
        Column(Modifier.padding(24.dp)) {
            Text("Add New password", fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(24.dp))
            GroceryTextField(pass, { pass = it }, "New Password",     label = "New Password",     isPassword = true)
            Spacer(Modifier.height(12.dp))
            GroceryTextField(conf, { conf = it }, "Confirm Password", label = "Confirm Password", isPassword = true)
            Spacer(Modifier.height(24.dp))
            GreenButton("Done", onDone)
        }
    }
}

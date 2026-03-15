package com.egrocery.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val GroceryTypography = Typography(
    displayLarge   = TextStyle(fontWeight = FontWeight.ExtraBold, fontSize = 32.sp, color = TextDark),
    headlineLarge  = TextStyle(fontWeight = FontWeight.Bold,      fontSize = 24.sp, color = TextDark),
    headlineMedium = TextStyle(fontWeight = FontWeight.Bold,      fontSize = 20.sp, color = TextDark),
    headlineSmall  = TextStyle(fontWeight = FontWeight.SemiBold,  fontSize = 18.sp, color = TextDark),
    titleLarge     = TextStyle(fontWeight = FontWeight.SemiBold,  fontSize = 16.sp, color = TextDark),
    titleMedium    = TextStyle(fontWeight = FontWeight.Medium,    fontSize = 14.sp, color = TextDark),
    titleSmall     = TextStyle(fontWeight = FontWeight.Medium,    fontSize = 12.sp, color = TextGray),
    bodyLarge      = TextStyle(fontWeight = FontWeight.Normal,    fontSize = 16.sp, color = TextDark),
    bodyMedium     = TextStyle(fontWeight = FontWeight.Normal,    fontSize = 14.sp, color = TextGray),
    bodySmall      = TextStyle(fontWeight = FontWeight.Normal,    fontSize = 12.sp, color = TextHint),
    labelLarge     = TextStyle(fontWeight = FontWeight.SemiBold,  fontSize = 14.sp, color = TextWhite),
    labelMedium    = TextStyle(fontWeight = FontWeight.Medium,    fontSize = 12.sp, color = TextGray),
    labelSmall     = TextStyle(fontWeight = FontWeight.Normal,    fontSize = 10.sp, color = TextHint),
)

private val LightColors = lightColorScheme(
    primary            = Green500,
    onPrimary          = White,
    primaryContainer   = Green100,
    onPrimaryContainer = Green700,
    secondary          = GreenAccent,
    onSecondary        = White,
    background         = White,
    onBackground       = TextDark,
    surface            = CardBg,
    onSurface          = TextDark,
    surfaceVariant     = LightGray,
    onSurfaceVariant   = TextGray,
    outline            = BorderGray,
    error              = BadgeRed,
)

@Composable
fun GroceryAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography  = GroceryTypography,
        content     = content
    )
}

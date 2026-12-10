package com.alexmartinez.dresium.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.alexmartinez.dresium.R

val iosevkaCharon = FontFamily(
    Font(R.font.iosevka_charon_regular, FontWeight.Normal),
    Font(R.font.iosevka_charon_bold, FontWeight.Bold),
    Font(R.font.iosevkacharon_light, FontWeight.Light),
    Font(R.font.iosevkacharon_medium, FontWeight.Medium),
    Font(R.font.iosevkacharon_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.iosevkacharon_bolditalic, FontWeight.Bold, FontStyle.Italic),
    Font(R.font.iosevkacharon_lightitalic, FontWeight.Light, FontStyle.Italic),
    Font(R.font.iosevkacharon_mediumitalic, FontWeight.Medium, FontStyle.Italic)
)

private val defaultTypography = Typography()

val Typography = Typography(
    displayLarge = defaultTypography.displayLarge.copy(fontFamily = iosevkaCharon),
    displayMedium = defaultTypography.displayMedium.copy(fontFamily = iosevkaCharon),
    displaySmall = defaultTypography.displaySmall.copy(fontFamily = iosevkaCharon),

    headlineLarge = defaultTypography.headlineLarge.copy(fontFamily = iosevkaCharon),
    headlineMedium = defaultTypography.headlineMedium.copy(fontFamily = iosevkaCharon),
    headlineSmall = defaultTypography.headlineSmall.copy(fontFamily = iosevkaCharon),

    titleLarge = defaultTypography.titleLarge.copy(fontFamily = iosevkaCharon),
    titleMedium = defaultTypography.titleMedium.copy(fontFamily = iosevkaCharon),
    titleSmall = defaultTypography.titleSmall.copy(fontFamily = iosevkaCharon),

    bodyLarge = defaultTypography.bodyLarge.copy(fontFamily = iosevkaCharon),
    bodyMedium = defaultTypography.bodyMedium.copy(fontFamily = iosevkaCharon),
    bodySmall = defaultTypography.bodySmall.copy(fontFamily = iosevkaCharon),

    labelLarge = defaultTypography.labelLarge.copy(fontFamily = iosevkaCharon),
    labelMedium = defaultTypography.labelMedium.copy(fontFamily = iosevkaCharon),
    labelSmall = defaultTypography.labelSmall.copy(fontFamily = iosevkaCharon)
)
/* Other default text styles to override
titleLarge = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Normal,
    fontSize = 22.sp,
    lineHeight = 28.sp,
    letterSpacing = 0.sp
),
labelSmall = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Medium,
    fontSize = 11.sp,
    lineHeight = 16.sp,
    letterSpacing = 0.5.sp
)
*/

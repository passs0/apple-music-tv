package com.applemusicktv.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Phase 0 design-system tokens for the Apple Music TV v2 UI overhaul.
 * Centralizes color roles, radii, spacing, and typography so screens can migrate
 * incrementally behind a feature flag without touching data or ViewModels.
 */
object AmTokens {
    object Colors {
        val accent = AppleRed
        val background = DeepBlack
        val surface = SurfaceDark
        val surfaceGlass = Color(0xCC1C1C1E)
        val surfaceGlassBorder = Color(0x26FFFFFF)
        val scrim = Color(0x99000000)
        val textPrimary = Color.White
        val textSecondary = Color(0xB3EBEBF5)
        val textTertiary = SubtleGray
        val labelUppercase = Color(0x99EBEBF5)
        val focusHalo = Color.White.copy(alpha = 0.22f)
        val focusBorder = Color.White.copy(alpha = 0.55f)
    }

    object Radii {
        val card = 14.dp
        val artwork = 12.dp
        val pill = 999.dp
        val panel = 16.dp
    }

    object Spacing {
        val xs = 4.dp
        val sm = 8.dp
        val md = 12.dp
        val lg = 20.dp
        val xl = 28.dp
        val shelfGap = 16.dp
        val sectionGap = 28.dp
    }

    object Type {
        val microLabel = TextStyle(
            fontFamily = SfPro,
            fontWeight = FontWeight.SemiBold,
            fontSize = 11.sp,
            lineHeight = 14.sp,
            letterSpacing = 0.8.sp,
        )
        val sectionTitle = TextStyle(
            fontFamily = SfPro,
            fontWeight = FontWeight.Bold,
            fontSize = 22.sp,
            lineHeight = 26.sp,
        )
        val cardTitle = TextStyle(
            fontFamily = SfPro,
            fontWeight = FontWeight.SemiBold,
            fontSize = 14.sp,
            lineHeight = 18.sp,
        )
        val cardSubtitle = TextStyle(
            fontFamily = SfPro,
            fontWeight = FontWeight.Normal,
            fontSize = 12.sp,
            lineHeight = 16.sp,
        )
        val heroTitle = TextStyle(
            fontFamily = SfPro,
            fontWeight = FontWeight.Bold,
            fontSize = 32.sp,
            lineHeight = 36.sp,
        )
    }

    const val FOCUSED_SCALE = 1.06f
    const val PRESSED_SCALE = 0.96f
}

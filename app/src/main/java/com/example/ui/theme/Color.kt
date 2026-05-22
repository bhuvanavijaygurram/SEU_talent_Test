package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Bento Grid Design Theme Palette
val SEUBentoBlue = Color(0xFF005AC1)       // Primary blue accent
val SEUBentoLightBlue = Color(0xFFD3E4FF)  // Main accent highlight
val SEUBentoDarkBlue = Color(0xFF001D35)   // Deep solid slate for main hero card and dark text
val SEUBentoBackground = Color(0xFFF3F4F9) // Warm light greyish/blue background
val SEUBentoBorder = Color(0xFFC3C6CF)     // Classic bento outline color
val SEUBentoGrayCard = Color(0xFFF2F0F4)   // Secondary solid grey card
val SEUBentoTextDark = Color(0xFF1B1B1F)   // Core dark text
val SEUBentoTextGray = Color(0xFF44474E)   // Sub-label/secondary text color

// Keep legacy variable definitions pointing to bento equivalents to ensure no broken references
val SEUDeepBlue = SEUBentoBlue
val SEUOrange = SEUBentoBlue
val SEUGold = SEUBentoDarkBlue
val WhiteBackground = SEUBentoBackground
val SurfaceLight = Color(0xFFFFFFFF)
val TextDark = SEUBentoTextDark
val TextSecondary = SEUBentoTextGray
val DividerColor = SEUBentoBorder

// Standard fallbacks
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = SEUBentoBlue
val PurpleGrey40 = SEUBentoTextGray
val Pink40 = Color(0xFF7D5260)


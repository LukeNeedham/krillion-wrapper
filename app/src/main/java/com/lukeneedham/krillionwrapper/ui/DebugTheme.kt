package com.lukeneedham.krillionwrapper.ui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import com.lukeneedham.common.ui.DebugTheme

/** The debug pages of the shared library in the game's deep-sea look, which is dark. The app has no other UI of its own. */
internal val KrillionDebugTheme = DebugTheme(
    background = Color(0xFF050A14),
    onBackground = Color(0xFFE8F1FF),
    surface = Color(0xFF101D33),
    onSurface = Color(0xFFE8F1FF),
    primary = Color(0xFFFF5D8F),
    onPrimary = Color(0xFF050A14),
    outline = Color(0xFF3A4A66),
    error = Color(0xFFFF6B6B),
    warning = Color(0xFFFFC857),
    fontFamily = FontFamily.Monospace,
)

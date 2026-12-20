package com.lukeneedham.krillionwrapper.ui

import androidx.compose.ui.graphics.Color

/** The one look of the app: the game's deep-sea look, which is dark. */
internal val DarkColors = AppThemeValues.Colors(
    background = Color(0xFF050A14),
    text = AppThemeValues.Colors.Text(
        primary = Color(0xFFE8F1FF),
        secondary = Color(0xFF8CA0BF),
    ),
    card = AppThemeValues.Colors.Card(
        background = Color(0xFF101D33),
        text = Color(0xFFE8F1FF),
    ),
    accent = AppThemeValues.Colors.Accent(
        background = Color(0xFFFF5D8F),
        text = Color(0xFF050A14),
    ),
    border = Color(0xFF3A4A66),
    status = AppThemeValues.Colors.Status(
        failed = Color(0xFFFF6B6B),
        warning = Color(0xFFFFC857),
    ),
    scrim = Color(0x99000000),
)

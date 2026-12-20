package com.lukeneedham.krillionwrapper.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.FontFamily
import com.lukeneedham.common.ui.DebugTheme

private val LocalAppTheme = staticCompositionLocalOf<AppThemeValues> { error("No AppTheme provided") }

object AppTheme {
    val current: AppThemeValues
        @Composable
        @ReadOnlyComposable
        get() = LocalAppTheme.current
}

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    val values = AppThemeValues(
        colors = DarkColors,
        typefaces = AppThemeValues.Typefaces(body = FontFamily.Monospace),
    )
    CompositionLocalProvider(LocalAppTheme provides values, content = content)
}

/** The shared library's debug pages take the app's colours and typeface through this one mapping. The library names its colours for Material slots, the app does not: this is the one place that translates. */
fun AppThemeValues.toDebugTheme() = DebugTheme(
    background = colors.background,
    onBackground = colors.text.primary,
    surface = colors.card.background,
    onSurface = colors.card.text,
    primary = colors.accent.background,
    onPrimary = colors.accent.text,
    outline = colors.border,
    error = colors.status.failed,
    warning = colors.status.warning,
    fontFamily = typefaces.body,
)

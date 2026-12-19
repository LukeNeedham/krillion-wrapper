package com.lukeneedham.krillionwrapper

import androidx.compose.runtime.Composable
import com.lukeneedham.common.ui.ProvideDebugSettings
import com.lukeneedham.krillionwrapper.ui.AppTheme
import com.lukeneedham.krillionwrapper.ui.toDebugTheme

/** The one composable [MainActivity] calls: the theme and the debug settings, then [AppNavigation]. */
@Composable
fun Root() {
    AppTheme {
        ProvideDebugSettings(theme = AppTheme.current.toDebugTheme()) {
            AppNavigation()
        }
    }
}

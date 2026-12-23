package com.lukeneedham.krillionwrapper

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.lukeneedham.common.webview.DebugGear
import com.lukeneedham.common.webview.WebViewHost
import com.lukeneedham.common.webview.WebViewScreen
import com.lukeneedham.krillionwrapper.game.GAME_LAYOUT_SCRIPT
import com.lukeneedham.krillionwrapper.game.GAME_LAYOUT_SELECTORS
import com.lukeneedham.krillionwrapper.game.GAME_SITE_CSS
import com.lukeneedham.krillionwrapper.game.GAME_URL
import com.lukeneedham.krillionwrapper.ui.KrillionDebugTheme

/**
 * The one activity: the game in a [WebViewHost], drawn full screen by [WebViewScreen] (both the shared library's: the page, Back, the retry
 * screen and, in debug builds, the debug button with the debug pages, the inspector and the layout report). Only the game's own values are here.
 */
class MainActivity : ComponentActivity() {
    private lateinit var host: WebViewHost

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        host = WebViewHost(
            application = application,
            siteUrl = GAME_URL,
            siteCss = GAME_SITE_CSS,
            backgroundColor = getColor(R.color.background),
            errorTitle = getString(R.string.error_title),
            retryLabel = getString(R.string.error_retry),
            textColor = 0xFFE8F1FF.toInt(),
            buttonColor = 0xFFFF5D8F.toInt(),
            buttonTextColor = 0xFF050A14.toInt(),
            debug = BuildConfig.DEBUG,
        )
        setContent {
            WebViewScreen(
                host = host,
                theme = KrillionDebugTheme,
                layoutSelectors = GAME_LAYOUT_SELECTORS,
                layoutScript = GAME_LAYOUT_SCRIPT,
                // The debug button is the app's: the library's gear, over the game's own menu buttons' row, where the page has nothing
                debugButton = { onClick ->
                    DebugGear(onClick, Modifier.align(Alignment.TopStart).padding(start = 50.dp, top = 15.dp))
                },
            )
        }
        host.start(savedInstanceState)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        host.saveState(outState)
    }

    override fun onDestroy() {
        host.destroy()
        super.onDestroy()
    }
}

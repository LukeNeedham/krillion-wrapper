package com.lukeneedham.krillionwrapper.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * The debug button of this app, passed to `WebViewScreen(debugButton = ...)` (debug builds only). The library draws no button of its own:
 * the look, size, icon and position are Krillion's, and it only decides what a click does, [onClick].
 *
 * A small translucent gear over the game's own menu buttons' row, where the page has nothing.
 */
@Composable
fun BoxScope.KrillionDebugButton(onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .align(Alignment.TopStart)
            .padding(start = 50.dp, top = 15.dp)
            .size(width = 40.dp, height = 32.dp)
            .clip(RoundedCornerShape(6.dp))
            .background(Color.Black.copy(alpha = 0.45f))
            .clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        BasicText("⚙", style = TextStyle(color = Color.White.copy(alpha = 0.9f), fontSize = 18.sp))
    }
}

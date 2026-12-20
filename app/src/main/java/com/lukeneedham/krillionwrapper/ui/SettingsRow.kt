package com.lukeneedham.krillionwrapper.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** One tappable entry of the settings sheet: a title and a line explaining it. */
@Composable
fun SettingsRow(title: String, detail: String, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val theme = AppTheme.current
    Column(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(horizontal = 4.dp, vertical = 10.dp),
    ) {
        BasicText(
            text = title,
            style = TextStyle(
                color = theme.colors.card.text,
                fontFamily = theme.typefaces.body,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
            ),
        )
        BasicText(
            text = detail,
            style = TextStyle(color = theme.colors.text.secondary, fontFamily = theme.typefaces.body, fontSize = 13.sp),
        )
    }
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        SettingsRow(
            title = "Inspect the page",
            detail = "Shows the elements of the game under your finger.",
            onClick = {},
            modifier = Modifier.background(AppTheme.current.colors.card.background),
        )
    }
}

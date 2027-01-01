package com.deos.droidnix.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val Scheme = darkColorScheme(
    primary = Violet,
    secondary = Cyan,
    background = Night,
    surface = Panel,
    onPrimary = TextMain,
    onBackground = TextMain,
    onSurface = TextMain
)

@Composable
fun DroidNixTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Scheme, content = content)
}

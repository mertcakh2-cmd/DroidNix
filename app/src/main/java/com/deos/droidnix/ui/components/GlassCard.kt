package com.deos.droidnix.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun GlassCard(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    androidx.compose.foundation.layout.Column(
        modifier = modifier
            .background(Brush.linearGradient(listOf(Color(0xE61B2540), Color(0xCC111827))), RoundedCornerShape(26.dp))
            .border(1.dp, Brush.linearGradient(listOf(Color(0x558F85FF), Color(0x2237C7C0), Color(0x226B7894))), RoundedCornerShape(26.dp))
            .padding(18.dp),
        content = content
    )
}

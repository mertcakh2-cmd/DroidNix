package com.deos.droidnix.ui.decoration

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke

@Composable
fun AnimatedBackdrop(content: @Composable () -> Unit) {
    val transition = rememberInfiniteTransition(label = "aurora")
    val drift = transition.animateFloat(
        initialValue = -0.15f, targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(14000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label = "drift"
    )
    Box(Modifier.fillMaxSize()) {
        Canvas(Modifier.fillMaxSize()) {
            drawRect(Brush.verticalGradient(listOf(Color(0xFF11162A), Color(0xFF080B14), Color(0xFF090D17))))
            val x = size.width * drift.value
            drawCircle(Brush.radialGradient(listOf(Color(0x665A4CFF), Color.Transparent), center = Offset(x, size.height * 0.12f), radius = size.width * 0.82f), radius = size.width * 0.82f, center = Offset(x, size.height * 0.12f))
            drawCircle(Brush.radialGradient(listOf(Color(0x2231C7C2), Color.Transparent), center = Offset(size.width * 0.98f, size.height * 0.76f), radius = size.width * 0.72f), radius = size.width * 0.72f, center = Offset(size.width * 0.98f, size.height * 0.76f))
            for (i in 0..18) {
                val px = (i * 73f % size.width)
                val py = (i * 131f % size.height)
                drawCircle(Color.White.copy(alpha = 0.13f), radius = if (i % 3 == 0) 2.2f else 1.1f, center = Offset(px, py))
            }
            drawCircle(Color(0x228B7CFF), radius = size.width * 0.42f, center = Offset(size.width * 0.95f, size.height * 0.08f), style = Stroke(width = 1f))
        }
        content()
    }
}

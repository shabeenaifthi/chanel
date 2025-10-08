package com.example.chanelcomposeapp.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalConfiguration
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun AnimatedGradientBackground() {
    val screenWidth = LocalConfiguration.current.screenWidthDp.toFloat()
    val screenHeight = LocalConfiguration.current.screenHeightDp.toFloat()

    val infiniteTransition = rememberInfiniteTransition(label = "background animation")

    // Animation for the first color blob
    val offset1 by infiniteTransition.animateValue(
        initialValue = Offset(0f, 0f),
        targetValue = Offset(screenWidth, screenHeight),
        typeConverter = TwoWayConverter(
            convertToVector = { AnimationVector2D(it.x, it.y) },
            convertFromVector = { Offset(it.v1, it.v2) }
        ),
        animationSpec = infiniteRepeatable(
            tween(durationMillis = 15000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "offset1"
    )

    // Animation for the second color blob
    val offset2 by infiniteTransition.animateValue(
        initialValue = Offset(screenWidth, 0f),
        targetValue = Offset(0f, screenHeight),
        typeConverter = TwoWayConverter(
            convertToVector = { AnimationVector2D(it.x, it.y) },
            convertFromVector = { Offset(it.v1, it.v2) }
        ),
        animationSpec = infiniteRepeatable(
            tween(durationMillis = 17000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "offset2"
    )

    // Animation for the third color blob
    val offset3 by infiniteTransition.animateValue(
        initialValue = Offset(0f, screenHeight),
        targetValue = Offset(screenWidth, 0f),
        typeConverter = TwoWayConverter(
            convertToVector = { AnimationVector2D(it.x, it.y) },
            convertFromVector = { Offset(it.v1, it.v2) }
        ),
        animationSpec = infiniteRepeatable(
            tween(durationMillis = 16000, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ), label = "offset3"
    )

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircleBlob(offset1, Color(0xFFAD3D7C).copy(alpha = 0.5f), size.width * 0.6f)
            drawCircleBlob(offset2, Color(0xFF3D66AD).copy(alpha = 0.5f), size.width * 0.5f)
            drawCircleBlob(offset3, Color(0xFF6CAD3D).copy(alpha = 0.4f), size.width * 0.7f)
        }
    }
}

private fun DrawScope.drawCircleBlob(offset: Offset, color: Color, radius: Float) {
    drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(color, Color.Transparent),
            center = offset,
            radius = radius
        ),
        radius = radius,
        center = offset
    )
}
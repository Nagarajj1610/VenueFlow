package com.venueflow.feature.attendee.ui.navigation

import android.graphics.PointF
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.graphicsLayer

@Composable
fun IndoorNavigationScreen(
    userPosition: PointF,
    pois: List<PointF>
) {
    var scale by remember { mutableStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }
    val state = rememberTransformableState { zoomChange, offsetChange, _ ->
        scale *= zoomChange
        offset += offsetChange
    }

    val pulseAnim = rememberInfiniteTransition()
    val pulseSize by pulseAnim.animateFloat(
        initialValue = 10f,
        targetValue = 20f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .transformable(state = state)
            .graphicsLayer(
                scaleX = scale,
                scaleY = scale,
                translationX = offset.x,
                translationY = offset.y
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            // Draw floor plan (Simplified as a rectangle for demo)
            drawRect(
                color = Color.LightGray.copy(alpha = 0.3f),
                size = size
            )

            // Draw POIs
            pois.forEach { poi ->
                drawCircle(
                    color = Color.Blue,
                    radius = 8f,
                    center = Offset(poi.x, poi.y)
                )
            }

            // Draw User Position (Pulsing dot)
            drawCircle(
                color = Color.Magenta,
                radius = pulseSize,
                center = Offset(userPosition.x, userPosition.y)
            )
            drawCircle(
                color = Color.Magenta.copy(alpha = 0.4f),
                radius = pulseSize * 1.5f,
                center = Offset(userPosition.x, userPosition.y)
            )
        }
    }
}

package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.finance.drift.core.theme.AccentLime
import com.finance.drift.core.theme.AccentViolet
import com.finance.drift.core.theme.AccentOrange

/**
 * Created by Satyajit on 03/05/26
 *
 * AppBackground — warm off-white (light) or near-black (dark) canvas
 * with three soft radial gradient blobs in lime, violet and orange.
 *
 * Matches the design's `PhoneBackdrop` — the blobs refract through
 * the GlassCard surfaces to create the glassmorphism depth effect.
 *
 * Usage:
 *   AppBackground {
 *       // screen content goes here
 *   }
 */
@Composable
fun AppBackground(
    modifier: Modifier = Modifier,
    isDark: Boolean = MaterialTheme.colorScheme.background.luminance() < 0.1f,
    content: @Composable BoxScope.() -> Unit,
) {
    val bgColor = MaterialTheme.colorScheme.background

    // Blob colors — vivid in light, dimmer in dark
    val limeBlob    = if (isDark) Color(0xFFC8FF3E).copy(alpha = 0.18f)
                      else        Color(0xFFC8FF3E).copy(alpha = 0.55f)
    val violetBlob  = if (isDark) Color(0xFF7C5CFF).copy(alpha = 0.22f)
                      else        Color(0xFF7C5CFF).copy(alpha = 0.32f)
    val orangeBlob  = if (isDark) Color(0xFFFF5B1F).copy(alpha = 0.15f)
                      else        Color(0xFFFF7A4D).copy(alpha = 0.30f)

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor)
            .drawBehind {
                // Top-right: lime blob
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(limeBlob, Color.Transparent),
                        center = Offset(x = size.width + 80f, y = -120f),
                        radius = 520f,
                    ),
                    radius = 520f,
                    center = Offset(x = size.width + 80f, y = -120f),
                )
                // Bottom-left: violet blob
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(violetBlob, Color.Transparent),
                        center = Offset(x = -120f, y = size.height + 80f),
                        radius = 480f,
                    ),
                    radius = 480f,
                    center = Offset(x = -120f, y = size.height + 80f),
                )
                // Middle: orange blob
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(orangeBlob, Color.Transparent),
                        center = Offset(x = size.width * 0.55f, y = size.height * 0.42f),
                        radius = 400f,
                    ),
                    radius = 400f,
                    center = Offset(x = size.width * 0.55f, y = size.height * 0.42f),
                )
            },
        content = content,
    )
}

/** Extension re-used from GlassCard.kt — avoid duplicate, but keep local here too. */
private fun Color.luminance(): Float =
    0.2126f * red + 0.7152f * green + 0.0722f * blue

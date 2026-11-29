package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.isSpecified
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Created by Satyajit on 03/05/26
 *
 * GlassCard — semi-transparent "glassmorphism" surface with a frosted look.
 *
 * Replicates the design's `GlassCard`:
 *   - 55% white (light) or 55% dark (dark mode) translucent background
 *   - Subtle white/dark glass border
 *   - 22dp corner radius
 *
 * True backdrop blur requires platform-specific code (API 31+ on Android).
 * The semi-transparent tint gives an equivalent visual on all targets.
 *
 * Usage:
 *   GlassCard {
 *       Text("Hello")
 *   }
 */
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 22.dp,
    intense: Boolean = false,
    isDark: Boolean = false,
    contentPadding: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    val alpha = if (intense) 0.72f else 0.55f
    val glassColor = if (isDark)
        Color(0xFF1E1E1C).copy(alpha = alpha)
    else
        Color.White.copy(alpha = alpha)

    val borderColor = if (isDark)
        Color.White.copy(alpha = 0.12f)
    else
        Color.White.copy(alpha = 0.80f)

    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .clip(shape)
            .background(glassColor)
            .border(width = 1.dp, color = borderColor, shape = shape)
            .then(if (contentPadding > 0.dp) Modifier.padding(contentPadding) else Modifier),
        content = content,
    )
}

/**
 * GlassCardThemed — picks light/dark automatically from MaterialTheme.
 * Convenient wrapper so callers don't need to pass isDark manually.
 */
@Composable
fun GlassCardThemed(
    modifier: Modifier = Modifier,
    cornerRadius: Dp = 22.dp,
    intense: Boolean = false,
    contentPadding: Dp = 0.dp,
    customBackground: Color = Color.Unspecified,
    content: @Composable BoxScope.() -> Unit,
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.1f
    val shape = RoundedCornerShape(cornerRadius)

    val glassColor: Color = when {
        customBackground.isSpecified -> customBackground
        isDark -> Color(0xFF1E1E1C).copy(alpha = if (intense) 0.72f else 0.55f)
        else   -> Color.White.copy(alpha = if (intense) 0.72f else 0.55f)
    }

    val borderColor = if (isDark) Color.White.copy(alpha = 0.12f)
    else Color.White.copy(alpha = 0.80f)

    Box(
        modifier = modifier
            .clip(shape)
            .background(glassColor)
            .border(1.dp, borderColor, shape)
            .then(if (contentPadding > 0.dp) Modifier.padding(contentPadding) else Modifier),
        content = content,
    )
}

/** Extension to get rough luminance of a Color (for dark-mode detection). */
private fun Color.luminance(): Float =
    0.2126f * red + 0.7152f * green + 0.0722f * blue

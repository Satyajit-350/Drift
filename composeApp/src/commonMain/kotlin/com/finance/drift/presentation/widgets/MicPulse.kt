package com.finance.drift.presentation.widgets

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.MicNone
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.finance.drift.core.theme.AccentLime
import com.finance.drift.core.theme.LightInk

/**
 * Created by Satyajit on 30/11/26
 *
 * MicPulse — lime mic button with a hard shadow and thin rings rippling out behind it.
 * Each ring grows from the button edge to [RING_REACH]× its radius and fades out;
 * [RING_COUNT] rings are evenly staggered so there is always one leaving the button.
 *
 * Usage:
 *   MicPulse(onClick = { startListening() })
 *   MicPulse(animate = false)   // two static rings, e.g. idle or reduced motion
 */
@Composable
fun MicPulse(
    modifier: Modifier = Modifier,
    animate: Boolean = true,
    buttonSize: Dp = 140.dp,
    contentDescription: String = "Record expense by voice",
    onClick: (() -> Unit)? = null,
) {
    val ringColor = MaterialTheme.colorScheme.onBackground
    val progress = ripplePhase(animate)

    Box(
        modifier = modifier
            .size(buttonSize * RING_REACH)
            .drawBehind {
                val buttonRadius = buttonSize.toPx() / 2f
                val stroke = Stroke(width = 1.5.dp.toPx())
                if (progress == null) {
                    // Static: two rings like the design.
                    drawCircle(ringColor.copy(alpha = 0.45f), buttonRadius * 1.3f, style = stroke)
                    drawCircle(ringColor.copy(alpha = 0.2f), buttonRadius * 1.62f, style = stroke)
                } else {
                    repeat(RING_COUNT) { index ->
                        val t = (progress + index.toFloat() / RING_COUNT) % 1f
                        val radius = buttonRadius * (1f + (RING_REACH - 1f) * t)
                        // Fade in over the first 15% so a ring never pops at the button edge.
                        val alpha = (t / 0.15f).coerceAtMost(1f) * (1f - t) * 0.55f
                        drawCircle(ringColor.copy(alpha = alpha), radius, style = stroke)
                    }
                }
            },
        contentAlignment = Alignment.Center,
    ) {
        Box(
            modifier = Modifier
                .size(buttonSize)
                .circleHardShadow(LightInk, offsetX = 6.dp, offsetY = 6.dp)
                .clip(CircleShape)
                .background(AccentLime)
                .border(2.dp, LightInk, CircleShape)
                .then(
                    if (onClick != null) Modifier.clickable(role = Role.Button, onClick = onClick)
                    else Modifier
                ),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.MicNone,
                contentDescription = contentDescription,
                tint = LightInk,
                modifier = Modifier.size(buttonSize * 0.32f),
            )
        }
    }
}

private const val RING_COUNT = 3
private const val RING_REACH = 1.75f

/** 0→1 every 2.4s while [enabled]; null when disabled so the static rings are drawn instead. */
@Composable
private fun ripplePhase(enabled: Boolean): Float? {
    if (!enabled) return null
    val transition = rememberInfiniteTransition(label = "mic ripple")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2400, easing = LinearEasing), RepeatMode.Restart),
        label = "mic ripple phase",
    )
    return phase
}

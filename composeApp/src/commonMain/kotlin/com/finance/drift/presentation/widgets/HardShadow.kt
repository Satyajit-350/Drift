package com.finance.drift.presentation.widgets

import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Created by Satyajit on 03/05/26
 *
 * Brutalist hard-offset drop shadow — simulates CSS `box-shadow: Xpx Ypx 0 color`.
 *
 * Three variants:
 *   hardShadow()        → square rect shadow (cards, buttons, chips)
 *   roundedHardShadow() → rounded-rect shadow (pill nav bar, rounded cards)
 *   circleHardShadow()  → circle shadow (FAB)
 */

/** Square rect shadow — for sharp-cornered brutalist elements. */
fun Modifier.hardShadow(
    color: Color,
    offsetX: Dp = 4.dp,
    offsetY: Dp = 4.dp,
): Modifier = this.drawBehind {
    drawRect(
        color = color,
        topLeft = Offset(x = offsetX.toPx(), y = offsetY.toPx()),
        size = size,
    )
}

/**
 * Rounded-rect shadow — must match the cornerRadius of the composable it's applied to,
 * otherwise the shadow will leak outside the visible corners.
 *
 * Usage (BottomNavBar pill with 28dp radius):
 *   Modifier.roundedHardShadow(color = borderColor, cornerRadius = 28.dp)
 */
fun Modifier.roundedHardShadow(
    color: Color,
    cornerRadius: Dp,
    offsetX: Dp = 3.dp,
    offsetY: Dp = 3.dp,
): Modifier = this.drawBehind {
    drawRoundRect(
        color = color,
        topLeft = Offset(x = offsetX.toPx(), y = offsetY.toPx()),
        size = size,
        cornerRadius = CornerRadius(cornerRadius.toPx()),
    )
}

/**
 * Circle shadow — for FAB and circular icon buttons.
 * Shifts the drawn circle by [offsetX]/[offsetY] relative to the centre.
 */
fun Modifier.circleHardShadow(
    color: Color,
    offsetX: Dp = 2.dp,
    offsetY: Dp = 2.dp,
): Modifier = this.drawBehind {
    drawCircle(
        color = color,
        radius = size.minDimension / 2f,
        center = Offset(
            x = center.x + offsetX.toPx(),
            y = center.y + offsetY.toPx(),
        ),
    )
}

/** 2dp square variant — chips, badges, small tiles. */
fun Modifier.hardShadowSm(color: Color): Modifier = hardShadow(color, 2.dp, 2.dp)

/** 5dp square variant — hero cards, large brutalist blocks. */
fun Modifier.hardShadowLg(color: Color): Modifier = hardShadow(color, 5.dp, 5.dp)

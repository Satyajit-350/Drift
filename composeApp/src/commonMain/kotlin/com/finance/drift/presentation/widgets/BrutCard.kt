package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Created by Satyajit on 03/05/26
 *
 * BrutCard — the brutalist surface block.
 * Sharp corners (no radius), ink border, hard offset drop shadow.
 *
 * Matches the design's `BrutBlock`:
 *   background: surface | ink | accent
 *   border: 1.5px solid ink
 *   box-shadow: 4px 4px 0 ink
 *   border-radius: 0
 *
 * Usage:
 *   BrutCard { Text("hello") }
 *   BrutCard(background = MaterialTheme.colorScheme.primary) { ... }  // lime
 *   BrutCard(background = MaterialTheme.colorScheme.onBackground) { ... }  // ink
 */
@Composable
fun BrutCard(
    modifier: Modifier = Modifier,
    background: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = MaterialTheme.colorScheme.outline,
    shadowOffset: Dp = 4.dp,
    contentPadding: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    Box(
        modifier = modifier
            .hardShadow(color = borderColor, offsetX = shadowOffset, offsetY = shadowOffset)
            .background(color = background, shape = RectangleShape)
            .border(width = 1.5.dp, color = borderColor)
            .then(if (contentPadding > 0.dp) Modifier.padding(contentPadding) else Modifier),
        content = content,
    )
}

/**
 * BrutCardAccent — pre-configured lime-accent brutalist card (primary CTA surface).
 */
@Composable
fun BrutCardAccent(
    modifier: Modifier = Modifier,
    shadowOffset: Dp = 4.dp,
    contentPadding: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    BrutCard(
        modifier = modifier,
        background = MaterialTheme.colorScheme.primary,  // AccentLime
        borderColor = MaterialTheme.colorScheme.outline,
        shadowOffset = shadowOffset,
        contentPadding = contentPadding,
        content = content,
    )
}

/**
 * BrutCardInk — pre-configured ink (dark) brutalist card.
 */
@Composable
fun BrutCardInk(
    modifier: Modifier = Modifier,
    shadowOffset: Dp = 4.dp,
    contentPadding: Dp = 0.dp,
    content: @Composable BoxScope.() -> Unit,
) {
    BrutCard(
        modifier = modifier,
        background = MaterialTheme.colorScheme.onBackground,
        borderColor = MaterialTheme.colorScheme.outline,
        shadowOffset = shadowOffset,
        contentPadding = contentPadding,
        content = content,
    )
}

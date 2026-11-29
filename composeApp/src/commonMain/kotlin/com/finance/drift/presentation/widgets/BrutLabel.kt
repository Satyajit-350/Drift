package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * BrutLabel — uppercase mono-style section label.
 * Matches the design's `BrutLabel` (font-mono, 10px, 0.12em letter-spacing).
 *
 * Usage:
 *   BrutLabel("SPENT TODAY")
 *   BrutLabel("QUICK LOG", color = MaterialTheme.colorScheme.onBackground)
 */
@Composable
fun BrutLabel(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurfaceVariant,
) {
    Text(
        text = text.uppercase(),
        modifier = modifier,
        style = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontSize = 10.sp,
            fontWeight = FontWeight.SemiBold,
            letterSpacing = 0.12.sp * 10, // ~0.12em at 10sp
            color = color,
            lineHeight = 14.sp,
        ),
    )
}

/**
 * BrutBadge — inline chip with border, ink background option.
 * Matches the design's `BrutBadge` (mono font, uppercase, border, padding).
 *
 * Usage:
 *   BrutBadge("↑ 12%")
 *   BrutBadge("● LISTENING", background = MaterialTheme.colorScheme.primary)
 */
@Composable
fun BrutBadge(
    text: String,
    modifier: Modifier = Modifier,
    background: Color = MaterialTheme.colorScheme.surface,
    contentColor: Color = MaterialTheme.colorScheme.onBackground,
    borderColor: Color = MaterialTheme.colorScheme.outline,
) {
    Box(
        modifier = modifier
            .background(background)
            .border(1.5.dp, borderColor)
            .hardShadowSm(borderColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text.uppercase(),
            style = TextStyle(
                fontFamily = FontFamily.Monospace,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 0.10.sp * 10,
                color = contentColor,
            ),
        )
    }
}

/**
 * SectionHeader — label + trailing action row (e.g. "RECENT" + "VIEW ALL →")
 */
@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    trailingText: String? = null,
    trailingColor: Color = MaterialTheme.colorScheme.onBackground,
) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BrutLabel(text = title, modifier = Modifier.weight(1f))
        if (trailingText != null) {
            Text(
                text = trailingText.uppercase(),
                style = TextStyle(
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.08.sp * 10,
                    color = trailingColor,
                ),
            )
        }
    }
}

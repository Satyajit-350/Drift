package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * QuickLogGrid — 2×2 grid of quick expense entry method tiles.
 *
 * Matches the design's "QUICK LOG · 4 WAYS" section on the Home screen:
 *   [Speak it · VOICE]  [Type it · MANUAL]
 *   [Snap receipt · OCR][Repeat last · ₹280]
 *
 * Usage:
 *   QuickLogGrid(
 *       onSpeak = { … },
 *       onType = { … },
 *       onSnap = { … },
 *       onRepeat = { … },
 *       lastExpenseLabel = "₹280 · LUNCH",
 *   )
 */
@Composable
fun QuickLogGrid(
    onSpeak: () -> Unit,
    onType: () -> Unit,
    onSnap: () -> Unit,
    onRepeat: () -> Unit,
    modifier: Modifier = Modifier,
    lastExpenseLabel: String = "LAST EXPENSE",
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val inkBg       = MaterialTheme.colorScheme.onBackground
    val inkFg       = MaterialTheme.colorScheme.background  // text on ink tile
    val limeBg      = MaterialTheme.colorScheme.primary
    val surfaceBg   = MaterialTheme.colorScheme.surface

    Column(modifier = modifier.fillMaxWidth()) {
        SectionHeader(
            title = "QUICK LOG",
            trailingText = "4 WAYS",
            modifier = Modifier.fillMaxWidth(),
        )
        Spacer(Modifier.height(8.dp))

        // Row 1
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            QuickLogTile(
                emoji = "🎙",
                title = "Speak it",
                subLabel = "VOICE · ~3S",
                background = inkBg,
                titleColor = inkFg,
                subColor = inkFg.copy(alpha = 0.7f),
                borderColor = borderColor,
                modifier = Modifier.weight(1f),
                onClick = onSpeak,
            )
            QuickLogTile(
                emoji = "✏️",
                title = "Type it",
                subLabel = "MANUAL · NUMPAD",
                background = limeBg,
                titleColor = MaterialTheme.colorScheme.onBackground,
                subColor = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f),
                borderColor = borderColor,
                modifier = Modifier.weight(1f),
                onClick = onType,
            )
        }

        Spacer(Modifier.height(8.dp))

        // Row 2
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            QuickLogTile(
                emoji = "📷",
                title = "Snap receipt",
                subLabel = "OCR · AUTO-FILL",
                background = surfaceBg,
                titleColor = MaterialTheme.colorScheme.onBackground,
                subColor = MaterialTheme.colorScheme.onSurfaceVariant,
                borderColor = borderColor,
                modifier = Modifier.weight(1f),
                onClick = onSnap,
            )
            QuickLogTile(
                emoji = "🔁",
                title = "Repeat last",
                subLabel = lastExpenseLabel.uppercase(),
                background = surfaceBg,
                titleColor = MaterialTheme.colorScheme.onBackground,
                subColor = MaterialTheme.colorScheme.onSurfaceVariant,
                borderColor = borderColor,
                modifier = Modifier.weight(1f),
                onClick = onRepeat,
            )
        }
    }
}

@Composable
private fun QuickLogTile(
    emoji: String,
    title: String,
    subLabel: String,
    background: Color,
    titleColor: Color,
    subColor: Color,
    borderColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .hardShadow(borderColor)
            .background(background)
            .border(1.5.dp, borderColor)
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Text(text = emoji, fontSize = 22.sp)
        Column {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 13.sp,
                    lineHeight = 16.sp,
                ),
                color = titleColor,
            )
            Text(
                text = subLabel,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = FontFamily.Monospace,
                    fontSize = 9.sp,
                ),
                color = subColor,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

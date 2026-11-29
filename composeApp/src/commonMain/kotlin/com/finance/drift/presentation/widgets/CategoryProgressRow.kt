package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * CategoryProgressRow — single category row with emoji, name, amount, and progress bar.
 *
 * Matches the design's "TOP CATEGORIES · APR" section on Home and Stats screens:
 *   🍕 Food          ₹4,200
 *   [████████████░░░] 84%
 *
 * Usage:
 *   CategoryProgressRow(
 *       emoji = "🍕",
 *       label = "Food",
 *       amountInr = 4200,
 *       fraction = 0.84f,
 *       barColor = MaterialTheme.colorScheme.primary,
 *   )
 *
 * For a list of categories, wrap in a GlassCardThemed:
 *   GlassCardThemed(contentPadding = 14.dp) {
 *       categories.forEachIndexed { i, cat ->
 *           CategoryProgressRow(…)
 *           if (i < categories.lastIndex) Spacer(Modifier.height(12.dp))
 *       }
 *   }
 */
@Composable
fun CategoryProgressRow(
    emoji: String,
    label: String,
    amountInr: Int,
    fraction: Float,
    modifier: Modifier = Modifier,
    barColor: Color = MaterialTheme.colorScheme.primary,
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val safeFraction = fraction.coerceIn(0f, 1f)

    Column(modifier = modifier.fillMaxWidth()) {
        // Top row: emoji + label + amount
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(text = emoji, fontSize = 16.sp)
            Spacer(Modifier.width(10.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = "₹${amountInr.toLocaleInr()}",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        Spacer(Modifier.height(5.dp))

        // Progress bar
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(MaterialTheme.colorScheme.surface)
                .border(1.5.dp, borderColor),
        ) {
            if (safeFraction > 0f) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(safeFraction)
                        .height(8.dp)
                        .background(barColor),
                )
            }
        }
    }
}

private fun Int.toLocaleInr(): String = when {
    this >= 1_00_000 -> {
        val tenths = (this * 10 / 1_00_000)
        "${tenths / 10}.${tenths % 10}L"
    }

    this >= 1_000 -> {
        val thousands = this / 1_000
        val remainder = this % 1_000
        if (remainder == 0) "${thousands},000"
        else "$thousands,${remainder.toString().padStart(3, '0')}"
    }

    else -> this.toString()
}

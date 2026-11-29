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
 * BalanceHeroCard — the home-screen hero glass card showing today's spend,
 * a budget progress bar, and week/month summary stats.
 *
 * Matches the design's glass hero card in ScreenHome:
 *   - "SPENT TODAY" label + large amount
 *   - Inline badge showing % vs daily budget
 *   - Brutalist progress bar (lime fill, ink border)
 *   - Two mini stat tiles: WEEK | MONTH
 *
 * Usage:
 *   BalanceHeroCard(
 *       spentToday = 633,
 *       dailyBudget = 1000,
 *       weekTotal = 3863,
 *       monthTotal = 14520,
 *       percentChange = "+12%",
 *   )
 */
@Composable
fun BalanceHeroCard(
    spentToday: Int,
    dailyBudget: Int,
    weekTotal: Int,
    monthTotal: Int,
    modifier: Modifier = Modifier,
    percentChange: String = "",
    isDark: Boolean = MaterialTheme.colorScheme.background.luminance() < 0.1f,
) {
    val progressFraction = (spentToday.toFloat() / dailyBudget).coerceIn(0f, 1f)
    val budgetPct = (progressFraction * 100).toInt()
    val overBudget = spentToday > dailyBudget
    val progressColor = if (overBudget) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.primary
    val borderColor = MaterialTheme.colorScheme.outline

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        intense = true,
        isDark = isDark,
        contentPadding = 20.dp,
    ) {
        Column {
            // Top row: label + change badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    BrutLabel(text = "SPENT TODAY")
                    Text(
                        text = "₹${spentToday.formatInr()}",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 44.sp,
                            letterSpacing = (-0.04).sp,
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                    Text(
                        text = "OF ₹${dailyBudget.formatInr()} DAILY · $budgetPct%",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Medium,
                            fontSize = 11.sp,
                        ),
                        color = if (overBudget) MaterialTheme.colorScheme.tertiary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 6.dp),
                    )
                }

                if (percentChange.isNotEmpty()) {
                    BrutBadge(
                        text = percentChange,
                        background = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onBackground,
                        borderColor = borderColor,
                    )
                }
            }

            Spacer(Modifier.height(14.dp))

            // Brutalist progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.5.dp, borderColor),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(progressFraction)
                        .height(10.dp)
                        .background(progressColor)
                        .then(
                            if (progressFraction < 1f)
                                Modifier.border(
                                    width = 0.dp,
                                    color = Color.Transparent
                                )
                            else Modifier
                        ),
                )
            }

            Spacer(Modifier.height(14.dp))

            // Mini stat tiles
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = androidx.compose.foundation.layout.Arrangement.spacedBy(8.dp),
            ) {
                StatTile(
                    label = "WEEK",
                    value = "₹${weekTotal.formatInr()}",
                    modifier = Modifier.weight(1f),
                )
                StatTile(
                    label = "MONTH",
                    value = "₹${monthTotal.formatInr()}",
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun StatTile(
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .background(MaterialTheme.colorScheme.surface)
            .border(1.5.dp, MaterialTheme.colorScheme.outline)
            .padding(10.dp),
    ) {
        Column {
            BrutLabel(text = label)
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    letterSpacing = (-0.02).sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

private fun Int.formatInr(): String = when {
    this >= 1_00_000 -> {
        val tenths = (this * 10 / 1_00_000)
        "${tenths / 10}.${tenths % 10}L"
    }
    this >= 1_000 -> {
        val tenths = (this * 10 / 1_000)
        "${tenths / 10}.${tenths % 10}k"
    }
    else -> this.toString()
}

private fun Color.luminance(): Float =
    0.2126f * red + 0.7152f * green + 0.0722f * blue

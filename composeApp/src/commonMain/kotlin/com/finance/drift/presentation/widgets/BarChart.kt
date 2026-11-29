package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.drift.presentation.model.BarEntry

/**
 * Created by Satyajit on 03/05/26
 *
 * BarChart — brutalist vertical bar chart.
 *
 * Matches the design's `BarChart`:
 *   - Square bars (no radius), ink border, no border on bottom
 *   - Highlighted bar (today/current) uses primary (lime) fill
 *   - All others use onBackground (ink) fill
 *   - Mono label below each bar
 *
 * Usage:
 *   BarChart(
 *       entries = listOf(
 *           BarEntry("M", 320f),
 *           BarEntry("T", 540f),
 *           BarEntry("S", 633f, isHighlighted = true),
 *       ),
 *       height = 120.dp,
 *   )
 */
@Composable
fun BarChart(
    entries: List<BarEntry>,
    modifier: Modifier = Modifier,
    height: Dp = 120.dp,
    maxValue: Float = entries.maxOfOrNull { it.value } ?: 1f,
    highlightColor: Color = MaterialTheme.colorScheme.primary,
    defaultColor: Color = MaterialTheme.colorScheme.onBackground,
    borderColor: Color = MaterialTheme.colorScheme.outline,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(height),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.Bottom,
    ) {
        entries.forEach { entry ->
            val fraction = if (maxValue > 0f) (entry.value / maxValue) else 0f
            val barColor = if (entry.isHighlighted) highlightColor else defaultColor

            Column(
                modifier = Modifier.weight(1f),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom,
            ) {
                // Bar
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight(fraction.coerceIn(0.02f, 1f))
                            .background(barColor)
                            .border(
                                width = 1.5.dp,
                                color = borderColor,
                            )
                            .then(
                                // Drop shadow for highlighted bar
                                if (entry.isHighlighted) Modifier.hardShadowSm(borderColor)
                                else Modifier
                            ),
                    )
                }

                // Label below bar
                Text(
                    text = entry.label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        fontWeight = if (entry.isHighlighted) FontWeight.Bold else FontWeight.Medium,
                    ),
                    color = if (entry.isHighlighted)
                        MaterialTheme.colorScheme.onBackground
                    else
                        MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}

/** Convenience builder for the week view (Mon–Sun). */
fun weekBarEntries(
    values: List<Float>,
    todayIndex: Int = 6,
): List<BarEntry> {
    val labels = listOf("M", "T", "W", "T", "F", "S", "S")
    return values.mapIndexed { i, v ->
        BarEntry(label = labels.getOrElse(i) { "" }, value = v, isHighlighted = i == todayIndex)
    }
}

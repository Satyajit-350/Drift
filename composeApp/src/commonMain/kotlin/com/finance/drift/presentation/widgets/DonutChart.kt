package com.finance.drift.presentation.widgets

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.drift.presentation.model.DonutSegment
import androidx.compose.foundation.Canvas
import kotlin.math.PI

/**
 * Created by Satyajit on 03/05/26
 *
 * DonutChart — category breakdown donut / ring chart.
 *
 * Matches the design's `Donut` component:
 *   - SVG arc segments drawn from -90° (top), no gap between segments
 *   - Inner label shows total (e.g. "₹14.5k") with a sublabel ("TOTAL SPENT")
 *   - Track (background ring) uses outlineVariant color
 *
 * Usage:
 *   DonutChart(
 *       segments = listOf(
 *           DonutSegment("Food", 4200f, Color(0xFFFF5B1F)),
 *           DonutSegment("Transport", 2800f, Color(0xFF7C5CFF)),
 *       ),
 *       centerLabel = "₹14.5k",
 *       centerSubLabel = "TOTAL SPENT",
 *   )
 */
@Composable
fun DonutChart(
    segments: List<DonutSegment>,
    modifier: Modifier = Modifier,
    size: Dp = 170.dp,
    strokeWidth: Dp = 26.dp,
    centerLabel: String = "",
    centerSubLabel: String = "",
    trackColor: Color = MaterialTheme.colorScheme.outlineVariant,
) {
    val total = segments.sumOf { it.value.toDouble() }.toFloat()
    val labelColor = MaterialTheme.colorScheme.onBackground
    val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant

    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.size(size)) {
            val stroke = strokeWidth.toPx()
            val diameter = this.size.minDimension - stroke
            val topLeft = Offset(stroke / 2, stroke / 2)
            val arcSize = Size(diameter, diameter)

            // Background track ring
            drawArc(
                color = trackColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = topLeft,
                size = arcSize,
                style = Stroke(width = stroke, cap = StrokeCap.Butt),
            )

            // Colored segments
            var startAngle = -90f
            segments.forEach { segment ->
                val sweep = (segment.value / total) * 360f
                drawArc(
                    color = segment.color,
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = stroke, cap = StrokeCap.Butt),
                )
                startAngle += sweep
            }
        }

        // Center label overlay
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            if (centerSubLabel.isNotEmpty()) {
                Text(
                    text = centerSubLabel.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 9.sp,
                        letterSpacing = 0.12.sp * 10,
                    ),
                    color = mutedColor,
                )
            }
            if (centerLabel.isNotEmpty()) {
                Text(
                    text = centerLabel,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 26.sp,
                        letterSpacing = (-0.02).sp,
                    ),
                    color = labelColor,
                )
            }
        }
    }
}

package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * SmartSuggestionBanner — auto-detected expense suggestion strip.
 *
 * Matches the design's "Auto-detected" SMS strip:
 *   ✨ Auto-detected: [Merchant · ₹Amount] from SMS · [LOG?]  ✕
 *
 * Used on the Home screen below the Quick Log grid. Highlights the
 * "LOG?" CTA inline to stand out without a separate button.
 *
 * Usage:
 *   SmartSuggestionBanner(
 *       merchant = "Zomato",
 *       amountInr = 420,
 *       onLog = { … },
 *       onDismiss = { … },
 *   )
 */
@Composable
fun SmartSuggestionBanner(
    merchant: String,
    amountInr: Int,
    onLog: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val accentViolet = Color(0xFF7C5CFF)
    val accentVioletBg = accentViolet.copy(alpha = 0.13f)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .hardShadowSm(borderColor)
            .background(accentVioletBg)
            .border(1.5.dp, borderColor)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Spark icon square
        Box(
            modifier = Modifier
                .size(28.dp)
                .background(accentViolet)
                .border(1.5.dp, borderColor),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = "✨", fontSize = 14.sp)
        }

        Spacer(Modifier.width(10.dp))

        // Message text with inline LOG? CTA
        Text(
            text = buildAnnotatedString {
                withStyle(SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("Auto-detected: ")
                }
                append("$merchant · ₹$amountInr from SMS · ")
                withStyle(
                    SpanStyle(
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        fontSize = 11.sp,
                        textDecoration = TextDecoration.Underline,
                    )
                ) {
                    append("LOG?")
                }
            },
            style = MaterialTheme.typography.bodySmall.copy(
                fontSize = 12.sp,
                lineHeight = 16.sp,
            ),
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier
                .weight(1f)
                .clickable(onClick = onLog),
        )

        Spacer(Modifier.width(8.dp))

        // Dismiss X
        Text(
            text = "✕",
            fontSize = 14.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier
                .clickable(onClick = onDismiss)
                .padding(4.dp),
        )
    }
}

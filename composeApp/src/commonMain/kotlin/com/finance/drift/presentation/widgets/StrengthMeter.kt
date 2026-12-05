package com.finance.drift.presentation.widgets

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.unit.dp
import com.finance.drift.core.theme.AccentLime

/**
 * Created by Satyajit on 30/11/26
 *
 * StrengthMeter — row of segments filled lime up to [filled], with a mono caption below.
 * Used for password strength; works for any "n of m" score.
 *
 * Usage:
 *   StrengthMeter(filled = 3, label = "STRONG · 11 CHARS")
 */
@Composable
fun StrengthMeter(
    filled: Int,
    label: String,
    modifier: Modifier = Modifier,
    segments: Int = 4,
) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier.clearAndSetSemantics { contentDescription = label },
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            repeat(segments) { index ->
                val fill by animateColorAsState(if (index < filled) AccentLime else colors.surfaceVariant, label = "segment")
                Box(Modifier.weight(1f).height(5.dp).background(fill).border(1.dp, colors.outline.copy(alpha = 0.6f)))
            }
        }
        BrutLabel(label)
    }
}

/**
 * TextDivider — hairline on both sides of a small mono label, e.g. "OR".
 */
@Composable
fun TextDivider(text: String, modifier: Modifier = Modifier) {
    val line = MaterialTheme.colorScheme.outlineVariant
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        HorizontalDivider(Modifier.weight(1f), color = line)
        BrutLabel(text)
        HorizontalDivider(Modifier.weight(1f), color = line)
    }
}

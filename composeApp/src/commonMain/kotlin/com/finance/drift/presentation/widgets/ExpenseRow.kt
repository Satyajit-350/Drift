package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.drift.presentation.model.ExpenseItem
import com.finance.drift.presentation.model.categoryById

/**
 * Created by Satyajit on 03/05/26
 *
 * ExpenseRow — a single expense list item.
 *
 * Layout:
 *   [CategoryEmoji] | [Label / Category·Time] | [-₹Amount]
 *
 * Matches the design's `ExpenseRow`:
 *   - 38×38dp category icon square with category color tint + ink border
 *   - Truncated label in display font
 *   - Mono uppercase CATEGORY · TIME subtitle
 *   - Right-aligned amount in display font
 *
 * Usage:
 *   ExpenseRow(expense = item)
 *   ExpenseRow(expense = item, showDivider = false, onClick = { … })
 */
@Composable
fun ExpenseRow(
    expense: ExpenseItem,
    modifier: Modifier = Modifier,
    showDivider: Boolean = true,
    onClick: (() -> Unit)? = null,
) {
    val category = categoryById(expense.categoryId)
    val borderColor = MaterialTheme.colorScheme.outline
    val softLine = MaterialTheme.colorScheme.outlineVariant

    Column(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable { onClick() } else Modifier),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            // Category icon square
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .background(category.color.copy(alpha = 0.13f))
                    .border(1.5.dp, borderColor),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = category.emoji,
                    fontSize = 18.sp,
                )
            }

            Spacer(Modifier.width(12.dp))

            // Label + meta
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = expense.label,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = "${category.label.uppercase()} · ${expense.timeLabel.uppercase()}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace,
                        fontSize = 10.sp,
                        letterSpacing = 0.05.sp * 10,
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }

            Spacer(Modifier.width(8.dp))

            // Amount
            Text(
                text = "−₹${expense.amountInr}",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    letterSpacing = (-0.01).sp,
                ),
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        if (showDivider) {
            Divider(color = softLine, thickness = 1.dp)
        }
    }
}

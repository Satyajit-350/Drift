package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * BrutButton — the brutalist button component.
 * Sharp corners, ink border, hard offset shadow, bold display font.
 *
 * Matches the design's `BrutButton`:
 *   primary=true  → lime background (accent)
 *   primary=false → surface background
 *   inverted=true → solid ink background (e.g. the Apple sign-in button)
 *   full=true     → fills available width
 *   loading=true  → spinner in place of the leading content, keeps its colours, ignores taps
 *
 * Usage:
 *   BrutButton(text = "SIGN IN", primary = true, onClick = { … })
 *   BrutButton(text = "RETRY", onClick = { … })
 *   BrutButton(text = "SAVE EXPENSE · ₹280", primary = true, full = true, onClick = { … })
 *   BrutButton(text = "SIGNING IN...", primary = true, loading = true, onClick = { … })
 */
@Composable
fun BrutButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    primary: Boolean = false,
    full: Boolean = false,
    enabled: Boolean = true,
    inverted: Boolean = false,
    loading: Boolean = false,
    leadingContent: (@Composable () -> Unit)? = null,
    trailingContent: (@Composable () -> Unit)? = null,
) {
    val leading: (@Composable () -> Unit)? = if (loading) ({ ButtonSpinner() }) else leadingContent
    val trailing = if (loading) null else trailingContent
    val borderColor = MaterialTheme.colorScheme.outline
    val bg = when {
        !enabled -> MaterialTheme.colorScheme.surfaceVariant
        primary  -> MaterialTheme.colorScheme.primary   // lime
        inverted -> MaterialTheme.colorScheme.onBackground   // solid ink
        else     -> MaterialTheme.colorScheme.surface
    }
    val textColor = when {
        !enabled -> MaterialTheme.colorScheme.onSurfaceVariant
        primary  -> Color(0xFF0E0E0C)
        inverted -> MaterialTheme.colorScheme.background
        else     -> MaterialTheme.colorScheme.onBackground
    }

    Row(
        modifier = modifier
            .then(if (full) Modifier.fillMaxWidth() else Modifier)
            .hardShadow(borderColor)
            .background(bg)
            .border(1.5.dp, borderColor)
            .clickable(enabled = enabled && !loading, onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        CompositionLocalProvider(LocalContentColor provides textColor) { leading?.invoke() }
        if (leading != null && text.isNotEmpty()) {
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        Text(
            text = text.uppercase(),
            color = textColor,
            style = MaterialTheme.typography.labelLarge.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                letterSpacing = (-0.01).sp,
            ),
        )
        if (trailing != null && text.isNotEmpty()) {
            androidx.compose.foundation.layout.Spacer(
                modifier = Modifier.padding(start = 8.dp)
            )
        }
        trailing?.invoke()
    }
}

/** Small spinner sized to the button's 15sp label; takes the label colour. */
@Composable
private fun ButtonSpinner() {
    CircularProgressIndicator(
        modifier = Modifier.size(18.dp),
        color = LocalContentColor.current,
        trackColor = Color.Transparent,
        strokeWidth = 2.dp,
    )
}

/**
 * Destructive variant — red text, surface background. Used for DELETE actions.
 */
@Composable
fun BrutButtonDestructive(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    full: Boolean = false,
) {
    BrutButton(
        text = text,
        onClick = onClick,
        modifier = modifier,
        primary = false,
        full = full,
        trailingContent = null,
    )
}

/**
 * Icon-only brutalist square button (e.g. back arrow, close X).
 */
@Composable
fun BrutIconButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Int = 36,
    content: @Composable () -> Unit,
) {
    val borderColor = MaterialTheme.colorScheme.outline
    Row(
        modifier = modifier
            .hardShadowSm(borderColor)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.5.dp, borderColor)
            .padding(8.dp)
            .clickable(onClick = onClick),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
    ) {
        content()
    }
}

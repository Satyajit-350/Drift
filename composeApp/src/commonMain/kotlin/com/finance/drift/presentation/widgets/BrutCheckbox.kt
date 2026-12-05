package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.finance.drift.core.theme.AccentLime
import com.finance.drift.core.theme.LightInk

/**
 * Created by Satyajit on 30/11/26
 *
 * BrutCheckbox — square ink-bordered box that fills lime with a check mark.
 * Pass `onCheckedChange = null` when a parent row handles the toggle (bigger touch target).
 *
 * Usage:
 *   BrutCheckbox(checked, onCheckedChange = { checked = it })
 *   Row(Modifier.toggleable(checked, onValueChange = …, role = Role.Checkbox)) { BrutCheckbox(checked, null); Text(…) }
 */
@Composable
fun BrutCheckbox(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    isError: Boolean = false,
    enabled: Boolean = true,
    size: Dp = 24.dp
) {
    val colors = MaterialTheme.colorScheme
    Box(
        modifier = modifier
            .size(size)
            .background(if (checked) AccentLime else colors.surface)
            .border(if (isError) 2.dp else 1.5.dp, if (isError) colors.error else colors.outline)
            .then(
                if (onCheckedChange != null) {
                    Modifier.toggleable(checked, enabled = enabled, role = Role.Checkbox, onValueChange = onCheckedChange)
                } else Modifier
            ),
        contentAlignment = Alignment.Center,
    ) {
        if (checked) Icon(Icons.Rounded.Check, contentDescription = null, tint = LightInk, modifier = Modifier.size(18.dp))
    }
}

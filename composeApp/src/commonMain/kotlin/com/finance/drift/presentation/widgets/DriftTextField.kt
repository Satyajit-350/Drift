package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 30/11/26
 *
 * DriftTextField — brutalist input: mono label on top, white box with an ink border,
 * optional icons on either side, and helper or error text underneath.
 *
 * [type] picks the keyboard and behaviour:
 *   Text      → plain text
 *   Name      → capitalises words
 *   Email     → email keyboard, no autocorrect
 *   Password  → dots + a built-in show/hide eye (replaces [trailingIcon])
 *   Number    → number pad, digits only
 *   Phone     → phone pad, digits and + only
 *
 * Usage:
 *   DriftTextField(email, onEmail, label = "EMAIL", type = DriftTextFieldType.Email)
 *   DriftTextField(pwd, onPwd, label = "PASSWORD", type = DriftTextFieldType.Password, errorText = "Too short")
 *   DriftTextField(q, onQ, placeholder = "Search", leadingIcon = Icons.Outlined.Search,
 *                  trailingIcon = Icons.Outlined.Close, onTrailingIconClick = { onQ("") })
 *   DriftTextField(amount, onAmount, label = "AMOUNT", type = DriftTextFieldType.Number, prefix = "₹", maxLength = 7)
 */
enum class DriftTextFieldType { Text, Name, Email, Password, Number, Phone }

@Composable
fun DriftTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    placeholder: String? = null,
    type: DriftTextFieldType = DriftTextFieldType.Text,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    onTrailingIconClick: (() -> Unit)? = null,
    trailingIconDescription: String? = null,
    prefix: String? = null,
    helperText: String? = null,
    errorText: String? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    maxLength: Int? = null,
    imeAction: ImeAction = ImeAction.Next,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    showPasswordDescription: String = "Show password",
    hidePasswordDescription: String = "Hide password",
) {
    val interactionSource = remember { MutableInteractionSource() }
    val focused by interactionSource.collectIsFocusedAsState()
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val colors = MaterialTheme.colorScheme
    val isError = errorText != null
    val borderColor = when {
        isError -> colors.error
        !enabled -> colors.outlineVariant
        else -> colors.outline
    }
    val inputStyle = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = 16.sp,
        color = if (enabled) colors.onSurface else colors.onSurfaceVariant,
    )

    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (label != null) BrutLabel(label)

        BasicTextField(
            value = value,
            onValueChange = { input ->
                val allowed = type.filter(input)
                onValueChange(if (maxLength != null) allowed.take(maxLength) else allowed)
            },
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    if (label != null) contentDescription = label
                    if (errorText != null) error(errorText)
                },
            enabled = enabled,
            readOnly = readOnly,
            singleLine = true,
            textStyle = inputStyle,
            cursorBrush = SolidColor(colors.onBackground),
            interactionSource = interactionSource,
            keyboardOptions = type.keyboardOptions(imeAction),
            keyboardActions = keyboardActions,
            visualTransformation = if (type == DriftTextFieldType.Password && !passwordVisible)
                PasswordVisualTransformation('•') else VisualTransformation.None,
            decorationBox = { innerTextField ->
                Row(
                    modifier = Modifier
                        .then(if (focused && !isError) Modifier.hardShadowSm(borderColor) else Modifier)
                        .background(if (enabled) colors.surface else colors.surfaceVariant)
                        .border(if (focused || isError) 2.dp else 1.5.dp, borderColor)
                        .heightIn(min = 56.dp)
                        .padding(start = if (leadingIcon != null) 14.dp else 18.dp, end = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    if (leadingIcon != null) {
                        Icon(leadingIcon, contentDescription = null, tint = colors.onSurfaceVariant, modifier = Modifier.size(20.dp))
                        Box(Modifier.padding(start = 10.dp))
                    }
                    if (prefix != null) {
                        Text(prefix, style = inputStyle.copy(color = colors.onSurfaceVariant), modifier = Modifier.padding(end = 6.dp))
                    }
                    Box(Modifier.weight(1f).padding(end = 12.dp)) {
                        if (value.isEmpty() && placeholder != null) {
                            Text(placeholder, style = inputStyle.copy(color = colors.onSurfaceVariant.copy(alpha = 0.6f)))
                        }
                        innerTextField()
                    }
                    when {
                        type == DriftTextFieldType.Password -> IconButton(
                            onClick = { passwordVisible = !passwordVisible },
                            enabled = enabled,
                        ) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                                contentDescription = if (passwordVisible) hidePasswordDescription else showPasswordDescription,
                                tint = colors.onSurfaceVariant,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        trailingIcon != null && onTrailingIconClick != null -> IconButton(
                            onClick = onTrailingIconClick,
                            enabled = enabled,
                        ) {
                            Icon(trailingIcon, trailingIconDescription, tint = colors.onSurfaceVariant, modifier = Modifier.size(20.dp))
                        }
                        trailingIcon != null -> Icon(
                            trailingIcon, trailingIconDescription, tint = colors.onSurfaceVariant,
                            modifier = Modifier.padding(end = 12.dp).size(20.dp),
                        )
                        else -> Box(Modifier.padding(end = 12.dp))
                    }
                }
            },
        )

        when {
            errorText != null -> Text(
                text = errorText,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                style = MaterialTheme.typography.bodySmall,
                color = colors.error,
            )
            helperText != null -> BrutLabel(helperText)
        }
    }
}

private fun DriftTextFieldType.filter(input: String): String = when (this) {
    DriftTextFieldType.Number -> input.filter(Char::isDigit)
    DriftTextFieldType.Phone -> input.filter { it.isDigit() || it == '+' }
    DriftTextFieldType.Email -> input.filterNot(Char::isWhitespace)
    else -> input
}

private fun DriftTextFieldType.keyboardOptions(imeAction: ImeAction) = when (this) {
    DriftTextFieldType.Text -> KeyboardOptions(imeAction = imeAction)
    DriftTextFieldType.Name -> KeyboardOptions(
        capitalization = KeyboardCapitalization.Words,
        keyboardType = KeyboardType.Text,
        imeAction = imeAction,
    )
    DriftTextFieldType.Email -> KeyboardOptions(
        autoCorrectEnabled = false,
        keyboardType = KeyboardType.Email,
        imeAction = imeAction,
    )
    DriftTextFieldType.Password -> KeyboardOptions(
        autoCorrectEnabled = false,
        keyboardType = KeyboardType.Password,
        imeAction = imeAction,
    )
    DriftTextFieldType.Number -> KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction)
    DriftTextFieldType.Phone -> KeyboardOptions(keyboardType = KeyboardType.Phone, imeAction = imeAction)
}

package com.finance.drift.presentation.ui.auth

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.Fingerprint
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.drift.core.theme.DriftTheme
import com.finance.drift.core.theme.LightInk
import com.finance.drift.domain.auth.PasswordStrength
import com.finance.drift.domain.common.DomainError
import com.finance.drift.presentation.ui.auth.state.AuthErrors
import com.finance.drift.presentation.ui.auth.state.AuthFieldError
import com.finance.drift.presentation.ui.auth.state.AuthNotice
import com.finance.drift.presentation.ui.auth.state.AuthTab
import com.finance.drift.presentation.ui.auth.state.AuthUiState
import com.finance.drift.presentation.widgets.AppBackground
import com.finance.drift.presentation.widgets.BrutBadge
import com.finance.drift.presentation.widgets.BrutButton
import com.finance.drift.presentation.widgets.BrutCheckbox
import com.finance.drift.presentation.widgets.BrutIconButton
import com.finance.drift.presentation.widgets.BrutLabel
import com.finance.drift.presentation.widgets.BrutSegmentedTabs
import com.finance.drift.presentation.widgets.DriftTextField
import com.finance.drift.presentation.widgets.DriftTextFieldType
import com.finance.drift.presentation.widgets.GlassCardThemed
import com.finance.drift.presentation.widgets.StrengthMeter
import com.finance.drift.presentation.widgets.TextDivider
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.resources.stringResource

/**
 * The Sign in / Sign up screen. [tab] decides the header, the fields and the button;
 * everything else (background, card, tab bar) is shared. Takes plain callbacks so previews need no ViewModel.
 */
@Composable
fun AuthScreen(
    tab: AuthTab,
    state: AuthUiState,
    onBack: (() -> Unit)?,
    onSelectTab: (AuthTab) -> Unit,
    onFullNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onAcceptedTermsChange: (Boolean) -> Unit,
    onSubmit: () -> Unit,
    onForgotPassword: () -> Unit,
    onNotAvailable: () -> Unit,
) {
    val enabled = !state.isSubmitting
    val errors = state.visibleErrors(tab)

    AppBackground {
        Column(
            modifier = Modifier
                .safeDrawingPadding()
                .widthIn(max = 520.dp)
                .fillMaxSize()
                .align(Alignment.TopCenter)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 12.dp),
        ) {
            // top badge
            BrutBadge(
                text = stringResource(if (tab == AuthTab.SignIn) Res.string.auth_sign_in_badge else Res.string.auth_sign_up_badge),
                background = MaterialTheme.colorScheme.primary,
                contentColor = LightInk,
            )
            Spacer(Modifier.height(16.dp))
            //heading
            Text(
                text = stringResource(if (tab == AuthTab.SignIn) Res.string.auth_sign_in_title else Res.string.auth_sign_up_title),
                modifier = Modifier.semantics { heading() },
                style = MaterialTheme.typography.headlineLarge.copy(fontSize = 32.sp),
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(Modifier.height(16.dp))
            //card
            GlassCardThemed(modifier = Modifier.fillMaxWidth(), intense = true, contentPadding = 20.dp) {
                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    //tabs for sign in and signUp
                    BrutSegmentedTabs(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(42.dp)
                            .border(1.5.dp, MaterialTheme.colorScheme.outline)
                            .selectableGroup(),
                        options = listOf(stringResource(Res.string.auth_tab_sign_in), stringResource(Res.string.auth_tab_sign_up)),
                        selectedIndex = tab.ordinal,
                        onSelect = { onSelectTab(AuthTab.entries[it]) },
                        enabled = enabled,
                    )
                    //based on the tab selected show the ui fields
                    when (tab) {
                        AuthTab.SignIn -> {
                            SignInFields(
                                state,
                                errors,
                                enabled,
                                onEmailChange,
                                onPasswordChange,
                                onSubmit,
                                onForgotPassword,
                            )
                        }
                        AuthTab.SignUp -> SignUpFields(state, errors, enabled, onFullNameChange, onEmailChange, onPasswordChange, onAcceptedTermsChange, onNotAvailable)
                    }
                    //error mesasge is visible over here
                    state.notice?.let { notice ->
                        Text(
                            text = stringResource(notice.message()),
                            modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                            style = MaterialTheme.typography.bodySmall,
                            color = if (notice is AuthNotice.Error) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    //submit buttons
                    val submitting = state.isSubmitting && !state.isSendingReset
                    BrutButton(
                        text = stringResource(
                            when {
                                tab == AuthTab.SignIn && submitting -> Res.string.auth_signing_in
                                tab == AuthTab.SignIn -> Res.string.auth_sign_in
                                submitting -> Res.string.auth_creating_account
                                else -> Res.string.auth_create_account
                            }
                        ),
                        onClick = onSubmit,
                        primary = true,
                        full = true,
                        // While its own request runs it stays lime with a spinner; any other request greys it out.
                        enabled = enabled || submitting,
                        loading = submitting,
                        trailingContent = if (tab == AuthTab.SignUp) {
                            { Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = LightInk, modifier = Modifier.size(20.dp)) }
                        } else null,
                    )
                    if (tab == AuthTab.SignIn) SocialSignIn(enabled, onNotAvailable)
                }
            }

            //show fingerprint button only in signin
            if (tab == AuthTab.SignIn) {
                Spacer(Modifier.height(32.dp))
                BrutButton(
                    text = stringResource(Res.string.auth_fingerprint),
                    onClick = onNotAvailable,
                    modifier = Modifier.align(Alignment.CenterHorizontally),
                    enabled = enabled,
                    leadingContent = { Icon(Icons.Outlined.Fingerprint, contentDescription = null, modifier = Modifier.size(20.dp)) },
                )
            }
            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun SignInFields(
    state: AuthUiState,
    errors: AuthErrors,
    enabled: Boolean,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onForgotPassword: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        EmailField(state.email, errors.email, enabled, onEmailChange)
        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
            DriftTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                label = stringResource(Res.string.auth_password),
                placeholder = stringResource(Res.string.auth_password_hint),
                type = DriftTextFieldType.Password,
                errorText = errors.password.message(),
                enabled = enabled,
                imeAction = ImeAction.Done,
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus(); onSubmit() }),
            )
            BrutLabel(
                modifier = Modifier.align(Alignment.End)
                    .padding(top = 4.dp)
                    .clickable(enabled = enabled, onClick = onForgotPassword),
                text = stringResource(if (state.isSendingReset) Res.string.auth_sending_reset else Res.string.auth_forgot)
            )
        }
    }
}

@Composable
private fun SignUpFields(
    state: AuthUiState,
    errors: AuthErrors,
    enabled: Boolean,
    onFullNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onAcceptedTermsChange: (Boolean) -> Unit,
    onNotAvailable: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
        DriftTextField(
            value = state.fullName,
            onValueChange = onFullNameChange,
            label = stringResource(Res.string.auth_full_name),
            placeholder = stringResource(Res.string.auth_full_name_hint),
            type = DriftTextFieldType.Name,
            errorText = errors.fullName.message(),
            enabled = enabled,
            maxLength = 60,
        )
        EmailField(state.email, errors.email, enabled, onEmailChange)
        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
            DriftTextField(
                value = state.password,
                onValueChange = onPasswordChange,
                label = stringResource(Res.string.auth_password),
                placeholder = stringResource(Res.string.auth_password_hint),
                type = DriftTextFieldType.Password,
                errorText = errors.password.message(),
                enabled = enabled,
                imeAction = ImeAction.Done,
                keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
            )
            PasswordStrengthMeter(state.password, state.passwordStrength)
        }
        TermsRow(state.acceptedTerms, errors.terms, enabled, onAcceptedTermsChange, onNotAvailable)
    }
}

@Composable
private fun EmailField(value: String, error: AuthFieldError?, enabled: Boolean, onChange: (String) -> Unit) {
    DriftTextField(
        value = value,
        onValueChange = onChange,
        label = stringResource(Res.string.auth_email),
        placeholder = stringResource(Res.string.auth_email_hint),
        type = DriftTextFieldType.Email,
        errorText = error.message(),
        enabled = enabled,
        maxLength = 254,
    )
}

@Composable
private fun PasswordStrengthMeter(password: String, strength: PasswordStrength) {
    val label = when (strength) {
        PasswordStrength.Empty -> stringResource(Res.string.auth_strength_hint)
        else -> stringResource(
            Res.string.auth_strength,
            stringResource(
                when (strength) {
                    PasswordStrength.Weak -> Res.string.auth_strength_weak
                    PasswordStrength.Fair -> Res.string.auth_strength_fair
                    PasswordStrength.Strong -> Res.string.auth_strength_strong
                    else -> Res.string.auth_strength_very_strong
                }
            ),
            password.length,
        )
    }
    StrengthMeter(filled = strength.ordinal, label = label)
}

@Composable
private fun TermsRow(
    accepted: Boolean,
    isError: Boolean,
    enabled: Boolean,
    onChange: (Boolean) -> Unit,
    onLinkClick: () -> Unit,
) {
    val terms = stringResource(Res.string.auth_terms)
    val privacy = stringResource(Res.string.auth_privacy)
    val sentence = stringResource(Res.string.auth_terms_sentence, terms, privacy)
    val linkStyle = TextLinkStyles(
        SpanStyle(
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold,
            textDecoration = TextDecoration.Underline,
        )
    )
    val text = buildAnnotatedString {
        append(sentence)
        for (word in listOf(terms, privacy)) {
            val start = sentence.indexOf(word)
            if (start >= 0) addLink(LinkAnnotation.Clickable(word, linkStyle) { onLinkClick() }, start, start + word.length)
        }
    }

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .toggleable(accepted, enabled = enabled, role = Role.Checkbox, onValueChange = onChange),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            BrutCheckbox(
                checked = accepted,
                onCheckedChange = null,
                isError = isError,
                enabled = enabled,
                size = 18.dp
            )
            Text(text, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        if (isError) {
            Text(
                text = stringResource(Res.string.auth_error_terms),
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error,
            )
        }
    }
}

@Composable
private fun SocialSignIn(enabled: Boolean, onClick: () -> Unit) {
    TextDivider(stringResource(Res.string.auth_or))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        BrutButton(
            text = stringResource(Res.string.auth_google),
            onClick = onClick,
            modifier = Modifier.weight(1f),
            enabled = enabled,
            leadingContent = { Image(painterResource(Res.drawable.google_logo), contentDescription = null, modifier = Modifier.size(20.dp)) },
        )
        BrutButton(
            text = stringResource(Res.string.auth_apple),
            onClick = onClick,
            modifier = Modifier.weight(1f),
            enabled = enabled,
            inverted = true,
            leadingContent = {
                Icon(painterResource(Res.drawable.apple_logo), contentDescription = null, tint = MaterialTheme.colorScheme.background, modifier = Modifier.size(20.dp))
            },
        )
    }
}

@Preview
@Composable
private fun SignInPreview() = AuthPreview(AuthTab.SignIn, dark = false)

@Composable
private fun AuthFieldError?.message(): String? = when (this) {
    null -> null
    AuthFieldError.Required -> stringResource(Res.string.auth_error_required)
    AuthFieldError.InvalidEmail -> stringResource(Res.string.auth_error_email)
    AuthFieldError.WeakPassword -> stringResource(Res.string.auth_error_weak_password)
}

private fun AuthNotice.message(): StringResource = when (this) {
    is AuthNotice.Error -> when (error) {
        DomainError.Auth.InvalidCredentials -> Res.string.auth_error_invalid_credentials
        DomainError.Auth.EmailTaken -> Res.string.auth_error_email_taken
        DomainError.Auth.WeakPassword -> Res.string.auth_error_weak_password
        DomainError.Auth.EmailNotConfirmed -> Res.string.auth_error_email_not_confirmed
        DomainError.Network, DomainError.Timeout -> Res.string.auth_error_network
        DomainError.RateLimited -> Res.string.auth_error_rate_limited
        DomainError.Unauthorized, is DomainError.Unknown -> Res.string.auth_error_failed
    }
    AuthNotice.ConfirmEmailSent -> Res.string.auth_confirm_email_sent
    AuthNotice.ResetEmailSent -> Res.string.auth_reset_email_sent
    AuthNotice.NotAvailableYet -> Res.string.auth_not_available
}

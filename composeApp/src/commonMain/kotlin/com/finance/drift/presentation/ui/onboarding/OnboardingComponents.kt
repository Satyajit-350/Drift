package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.selection.toggleable
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowRightAlt
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.finance.drift.core.theme.DriftTheme
import com.finance.drift.presentation.widgets.*
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import kotlin.math.roundToInt

@Composable
fun OnboardingScaffold(
    step: OnboardingStep,
    saving: Boolean,
    failed: Boolean,
    onBack: () -> Unit,
    onSkip: () -> Unit,
    onContinue: () -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    val scrollState = rememberScrollState()
    LaunchedEffect(step) { scrollState.scrollTo(0) }
    AppBackground {
        Column(
            modifier = Modifier.safeDrawingPadding()
                .widthIn(max = 600.dp)
                .fillMaxSize()
                .align(Alignment.TopCenter)
                .padding(horizontal = 24.dp)
        ) {
            //top section
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (step != OnboardingStep.Welcome) {
                    TextButton(
                        onClick = onBack,
                        enabled = !saving
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowLeft,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                contentDescription = "arrowBackward"
                            )
                            Text(
                                text = stringResource(Res.string.ob_back),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Spacer(Modifier.weight(1f))
                if (step != OnboardingStep.Budget) {
                    TextButton(onClick = onSkip) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = stringResource(Res.string.ob_skip),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Icon(
                                imageVector = Icons.Default.KeyboardArrowRight,
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                contentDescription = "arrowForward"
                            )
                        }
                    }
                }
            }

            //middle content
            Column(
                modifier = Modifier.weight(1f).verticalScroll(scrollState).padding(vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                content = content
            )

            //bottom section
            Column(
                Modifier.fillMaxWidth().padding(top = 16.dp, bottom = 24.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OnboardingProgress(step.ordinal)
                if (failed){
                    Text(
                        modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite },
                        text = stringResource(Res.string.ob_error),
                        color = MaterialTheme.colorScheme.error)
                }
                BrutButton(
                    text = stringResource(
                        when {
                            saving -> Res.string.ob_saving
                            failed -> Res.string.ob_retry
                            step == OnboardingStep.Budget -> Res.string.ob_start
                            else -> Res.string.ob_next
                        }
                    ),
                    onClick = onContinue, primary = true, full = true, enabled = !saving,
                )
            }
        }
    }
}

@Composable
fun OnboardingProgress(index: Int) {
    val description = stringResource(Res.string.ob_progress, index + 1)
    Row(
        Modifier.fillMaxWidth().semantics { contentDescription = description },
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        repeat(3) { step ->
            Box(
                Modifier.weight(if (index == step) 2f else 1f).height(4.dp)
                    .background(if (index == step) MaterialTheme.colorScheme.onBackground else MaterialTheme.colorScheme.outlineVariant)
            )
        }
    }
}

@Composable
fun OnboardingHeroFrame(content: @Composable BoxScope.() -> Unit) {
    GlassCardThemed(Modifier.fillMaxWidth(), intense = true, contentPadding = 16.dp) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(
                Modifier.fillMaxWidth().heightIn(min = 200.dp),
                contentAlignment = Alignment.Center,
                content = content
            )
        }
    }
}

/** The hero can be Compose art, Image(painterResource(...)), or a future animation player. */
@Composable
fun OnboardingIntroPage(title: String, description: String, hero: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(24.dp)) {
        hero()
        Text(title, style = MaterialTheme.typography.headlineLarge)
        Text(
            description,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

internal fun formatRupees(minor: Long): String {
    val digits = (minor / 100).toString()
    return "₹" + if (digits.length > 3) digits.dropLast(3) + "," + digits.takeLast(3) else digits
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun BudgetSetupContent(
    state: OnboardingUiState, onBudget: (Long) -> Unit,
    onPreference: (NotificationPreference, Boolean) -> Unit
) {
    val setup = state.setup
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text(
            stringResource(Res.string.ob_budget_title),
            style = MaterialTheme.typography.headlineLarge
        )
        Text(
            stringResource(Res.string.ob_budget_body),
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        GlassCardThemed(Modifier.fillMaxWidth(), intense = true, contentPadding = 24.dp) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                val limitLabel = stringResource(Res.string.ob_limit)
                BrutLabel(limitLabel)
                Text(
                    formatRupees(setup.dailyLimitMinor),
                    style = MaterialTheme.typography.displaySmall,
                    modifier = Modifier.padding(vertical = 16.dp)
                )
                Slider(
                    value = setup.dailyLimitMinor.toFloat(), onValueChange = {
                        onBudget((it / 5000).roundToInt() * 5000L)
                    }, valueRange = 20_000f..250_000f, steps = 45, enabled = !state.isSaving,
                    modifier = Modifier.semantics { contentDescription = limitLabel })
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(formatRupees(20_000)); Text(formatRupees(250_000))
                }
            }
        }
        BrutLabel(stringResource(Res.string.ob_quick))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf(50_000L, 100_000L, 150_000L, 200_000L).forEach { amount ->
                FilterChip(
                    selected = setup.dailyLimitMinor == amount, onClick = { onBudget(amount) },
                    enabled = !state.isSaving, label = { Text(formatRupees(amount)) })
            }
        }
        BrutLabel(stringResource(Res.string.ob_notify))
        GlassCardThemed(Modifier.fillMaxWidth(), contentPadding = 16.dp) {
            Column {
                PreferenceToggleRow(
                    stringResource(Res.string.ob_alert),
                    setup.alertAtEightyPercent,
                    !state.isSaving
                ) {
                    onPreference(NotificationPreference.EightyPercent, it)
                }
                HorizontalDivider()
                PreferenceToggleRow(
                    stringResource(Res.string.ob_daily),
                    setup.dailySummary,
                    !state.isSaving
                ) {
                    onPreference(NotificationPreference.DailySummary, it)
                }
                HorizontalDivider()
                PreferenceToggleRow(
                    stringResource(Res.string.ob_weekly),
                    setup.weeklyReport,
                    !state.isSaving
                ) {
                    onPreference(NotificationPreference.WeeklyReport, it)
                }
            }
        }
        Text(
            stringResource(Res.string.ob_preferences_note),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
fun PreferenceToggleRow(
    label: String,
    checked: Boolean,
    enabled: Boolean,
    onChecked: (Boolean) -> Unit
) {
    Row(
        Modifier.fillMaxWidth().toggleable(
            value = checked, enabled = enabled, role = Role.Switch,
            onValueChange = onChecked
        ).padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, Modifier.weight(1f).padding(end = 12.dp))
        Switch(checked = checked, onCheckedChange = null, enabled = enabled)
    }
}


/** Demonstrates that hero content is replaceable without a ViewModel or repository. */
@Preview
@Composable
private fun WelcomeSlotPreview() {
    DriftTheme {
        OnboardingScaffold(OnboardingStep.Welcome, false, false, {}, {}, {}) {
            OnboardingIntroPage(
                title = stringResource(Res.string.ob_welcome_title),
                description = stringResource(Res.string.ob_welcome_body)
            ) {
                OnboardingHeroFrame {
                    Text(stringResource(Res.string.ob_example_amount))
                }
            }
        }
    }
}

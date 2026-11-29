package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.finance.drift.core.theme.DriftTheme
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import androidx.compose.material3.Text

@Preview
@Composable
private fun BudgetLightPreview() = BudgetPreview(false)

@Preview
@Composable
private fun BudgetDarkPreview() = BudgetPreview(true)

@Composable
private fun BudgetPreview(dark: Boolean) {
    DriftTheme(darkTheme = dark) {
        OnboardingScaffold(OnboardingStep.Budget, false, false, {}, {}, {}) {
            BudgetSetupContent(OnboardingUiState(step = OnboardingStep.Budget), {}, { _, _ -> })
        }
    }
}

/** Demonstrates that hero content is replaceable without a ViewModel or repository. */
@Preview
@Composable
private fun WelcomeSlotPreview() {
    DriftTheme {
        OnboardingScaffold(OnboardingStep.Welcome, false, false, {}, {}, {}) {
            OnboardingIntroPage(stringResource(Res.string.ob_welcome_title), stringResource(Res.string.ob_welcome_body)) {
                OnboardingHeroFrame(stringResource(Res.string.ob_receipt_label)) {
                    Text(stringResource(Res.string.ob_example_amount))
                }
            }
        }
    }
}

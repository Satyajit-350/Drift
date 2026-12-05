package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.widgets.MicPulse
import com.finance.drift.presentation.widgets.ReceiptCardData
import com.finance.drift.presentation.widgets.ReceiptStack
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource

@Composable
fun OnboardingRoute(model: OnboardingViewModel = koinViewModel()) {
    //screen state
    val state by model.state.collectAsStateWithLifecycle()
    val reducedMotion = platformReducedMotion()

    NavDisplay(
        backStack = state.backStack,
        onBack = model::back,
        transitionSpec = {
            if (reducedMotion) {
                fadeIn(snap()) togetherWith fadeOut(snap())
            } else {
                // Forward: New screen slides in from the right, old screen slides out to the left
                slideInHorizontally(
                    animationSpec = tween(250),
                    initialOffsetX = { fullWidth -> fullWidth }
                ) togetherWith slideOutHorizontally(
                    animationSpec = tween(250),
                    targetOffsetX = { fullWidth -> -fullWidth }
                )
            }
        },
        popTransitionSpec = {
            if (reducedMotion) {
                fadeIn(snap()) togetherWith fadeOut(snap())
            } else {
                // Back: Previous screen slides in from the left, current screen slides out to the right
                slideInHorizontally(
                    animationSpec = tween(250),
                    initialOffsetX = { fullWidth -> -fullWidth }
                ) togetherWith slideOutHorizontally(
                    animationSpec = tween(250),
                    targetOffsetX = { fullWidth -> fullWidth }
                )
            }
        },
        entryProvider = { step ->
            NavEntry(step) {
                OnboardingScaffold(step, state.isSaving, state.saveFailed, model::back, model::skip,
                    { if (step == OnboardingStep.Budget) model.finish() else model.next() }) {
                    when (step) {
                        OnboardingStep.Welcome -> OnboardingIntroPage(
                            title = stringResource(Res.string.ob_welcome_title),
                            description = stringResource(Res.string.ob_welcome_body),
                        ) {
                            ReceiptHero()
                        }
                        OnboardingStep.Voice -> OnboardingIntroPage(
                            title = stringResource(Res.string.ob_voice_title),
                            description = stringResource(Res.string.ob_voice_body),
                        ) {
                            VoiceHero()
                        }
                        OnboardingStep.Budget -> BudgetSetupContent(state, model::selectBudget, model::setPreference)
                    }
                }
            }
        },
    )
}

@Composable
private fun ReceiptHero() {
    OnboardingHeroFrame {
        ReceiptStack(
            cardWidth = 360.dp,
            receipts = listOf(
                ReceiptCardData("RECEIPT 042", "₹450", "06.11.26", "FOOD · LUNCH"),
                ReceiptCardData("RECEIPT 043", "₹120", "07.11.26", "TRANSPORT · AUTO"),
                ReceiptCardData("RECEIPT 044", "₹1,299", "08.11.26", "SHOPPING · SHOES"),
                ReceiptCardData("RECEIPT 045", "₹349", "08.11.26", "FUN · MOVIES"),
            )
        )
    }
}

@Composable
private fun VoiceHero() {
    OnboardingHeroFrame {
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            MicPulse(onClick = {})
        }
    }
}

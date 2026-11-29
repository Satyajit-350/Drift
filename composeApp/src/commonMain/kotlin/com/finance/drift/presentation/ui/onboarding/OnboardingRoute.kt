package com.finance.drift.presentation.ui.onboarding

import com.finance.drift.presentation.ui.onboarding.state.*
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.compose.viewmodel.koinViewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.finance.drift.presentation.widgets.BrutLabel
import drift.composeapp.generated.resources.*
import org.jetbrains.compose.resources.stringResource
import kotlin.math.sin

@Composable
fun OnboardingRoute(model: OnboardingViewModel = koinViewModel()) {
    val state by model.state.collectAsStateWithLifecycle()
    val lifecycle by LocalLifecycleOwner.current.lifecycle.currentStateFlow.collectAsState()
    val reducedMotion = platformReducedMotion()
    val animate = lifecycle.isAtLeast(Lifecycle.State.RESUMED) && !reducedMotion
    // All steps share the ViewModel owned by the parent Onboarding NavEntry.
    NavDisplay(
        backStack = state.backStack,
        onBack = model::back,
        transitionSpec = {
            if (reducedMotion) fadeIn(snap()) togetherWith fadeOut(snap())
            else fadeIn(tween(220)) togetherWith fadeOut(tween(120))
        },
        popTransitionSpec = {
            if (reducedMotion) fadeIn(snap()) togetherWith fadeOut(snap())
            else fadeIn(tween(220)) togetherWith fadeOut(tween(120))
        },
        entryProvider = { step ->
            NavEntry(step) {
                OnboardingScaffold(step, state.isSaving, state.saveFailed, model::back, model::skip,
                    { if (step == OnboardingStep.Budget) model.finish() else model.next() }) {
                    when (step) {
                        OnboardingStep.Welcome -> OnboardingIntroPage(
                            stringResource(Res.string.ob_welcome_title), stringResource(Res.string.ob_welcome_body),
                        ) { ReceiptHero(animate && step == state.step) }
                        OnboardingStep.Voice -> OnboardingIntroPage(
                            stringResource(Res.string.ob_voice_title), stringResource(Res.string.ob_voice_body),
                        ) { VoiceHero(animate && step == state.step) }
                        OnboardingStep.Budget -> BudgetSetupContent(state, model::selectBudget, model::setPreference)
                    }
                }
            }
        },
    )
}

@Composable
private fun animatedPhase(enabled: Boolean): Float {
    if (!enabled) return 0f
    val transition = rememberInfiniteTransition(label = "hero")
    val phase by transition.animateFloat(0f, 6.28318f,
        infiniteRepeatable(tween(2400, easing = LinearEasing)), label = "hero phase")
    return phase
}

@Composable
private fun ReceiptHero(animate: Boolean) {
    val phase = animatedPhase(animate)
    OnboardingHeroFrame(stringResource(Res.string.ob_receipt_label)) {
        Box(Modifier.widthIn(max = 240.dp).fillMaxWidth().height(150.dp).rotate(-6f)
            .background(MaterialTheme.colorScheme.surface).border(1.5.dp, MaterialTheme.colorScheme.onBackground))
        Column(Modifier.widthIn(max = 240.dp).fillMaxWidth().rotate(3f + sin(phase) * 2f)
            .background(MaterialTheme.colorScheme.primary).border(1.5.dp, MaterialTheme.colorScheme.onBackground)
            .padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            BrutLabel(stringResource(Res.string.ob_receipt), color = Color(0xFF0E0E0C))
            Text(stringResource(Res.string.ob_example_amount), style = MaterialTheme.typography.headlineLarge, color = Color(0xFF0E0E0C))
            BrutLabel(stringResource(Res.string.ob_food), color = Color(0xFF0E0E0C))
        }
    }
}

@Composable
private fun VoiceHero(animate: Boolean) {
    val phase = animatedPhase(animate)
    OnboardingHeroFrame(stringResource(Res.string.ob_voice_label)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Row(Modifier.fillMaxWidth().height(80.dp), horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically) {
                repeat(14) { index ->
                    Box(Modifier.weight(1f).height((18 + 50 * kotlin.math.abs(sin(phase + index * .9f))).dp)
                        .background(MaterialTheme.colorScheme.onBackground))
                }
            }
            Text(stringResource(Res.string.ob_voice_example), style = MaterialTheme.typography.titleLarge)
            BrutLabel(stringResource(Res.string.ob_food))
        }
    }
}

package com.finance.drift.presentation.ui.onboarding

import androidx.compose.runtime.Composable
import platform.UIKit.UIAccessibilityIsReduceMotionEnabled


@Composable
actual fun platformReducedMotion(): Boolean = UIAccessibilityIsReduceMotionEnabled()

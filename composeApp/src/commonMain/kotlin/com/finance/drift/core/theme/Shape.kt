package com.finance.drift.core.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// ─────────────────────────────────────────────
//  DRIFT · Shapes
//  Brutalist influence — mostly sharp or subtly rounded
// ─────────────────────────────────────────────

val DriftShapes = Shapes(
    // Extra small — chips, tags, small badges
    extraSmall = RoundedCornerShape(4.dp),
    // Small — buttons, input fields
    small      = RoundedCornerShape(8.dp),
    // Medium — cards, bottom sheets
    medium     = RoundedCornerShape(12.dp),
    // Large — modals, large cards
    large      = RoundedCornerShape(16.dp),
    // Extra large — bottom sheets, full screen cards
    extraLarge = RoundedCornerShape(24.dp),
)

// ── Custom shape tokens ───────────────────────
object DriftRadius {
    val None     = RoundedCornerShape(0.dp)      // brutalist — sharp edges
    val XSmall   = RoundedCornerShape(4.dp)      // tags, chips
    val Small    = RoundedCornerShape(8.dp)      // buttons, inputs
    val Medium   = RoundedCornerShape(12.dp)     // cards
    val Large    = RoundedCornerShape(16.dp)     // modals
    val XLarge   = RoundedCornerShape(24.dp)     // bottom sheets
    val Full     = RoundedCornerShape(50.dp)     // pills, FAB, avatars
    // Accent bar — top-only rounded (brutalist header bar)
    val TopOnly  = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp)
    // Category icon container
    val Icon     = RoundedCornerShape(10.dp)
}

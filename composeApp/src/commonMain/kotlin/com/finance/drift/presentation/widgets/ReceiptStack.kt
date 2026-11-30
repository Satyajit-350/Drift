package com.finance.drift.presentation.widgets

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.lerp
import androidx.compose.ui.unit.sp
import com.finance.drift.core.theme.AccentLime
import com.finance.drift.core.theme.LightInk
import kotlinx.coroutines.delay

/**
 * Created by Satyajit on 29/11/26
 *
 * ReceiptStack — two tilted receipt cards, lime in front and a blank one behind.
 * Every few seconds the front card slides back behind the stack (turning blank),
 * the old back card falls away, and the next receipt deals in on top.
 *
 * Usage:
 *   ReceiptStack(receipts = listOf(ReceiptCardData("RECEIPT 042", "₹450", "26·04", "FOOD · LUNCH"), …))
 *   ReceiptStack(receipts, animate = false)   // static, e.g. when reduced motion is on
 */
data class ReceiptCardData(
    val label: String,
    val amount: String,
    val date: String,
    val category: String,
)

@Composable
fun ReceiptStack(
    receipts: List<ReceiptCardData>,
    modifier: Modifier = Modifier,
    animate: Boolean = true,
    cardWidth: Dp = 260.dp,
    holdMillis: Long = 1800,
) {
    require(receipts.isNotEmpty()) { "ReceiptStack needs at least one receipt" }
    var frontIndex by remember { mutableIntStateOf(0) }
    val progress = remember { Animatable(0f) }

    LaunchedEffect(animate, receipts.size) {
        progress.snapTo(0f)
        if (!animate || receipts.size < 2) return@LaunchedEffect
        while (true) {
            delay(holdMillis)
            progress.animateTo(1f, tween(durationMillis = 700, easing = FastOutSlowInEasing))
            frontIndex = (frontIndex + 1) % receipts.size
            progress.snapTo(0f)
        }
    }

    val p = progress.value
    fun receiptAt(offset: Int) = receipts[(frontIndex + offset).mod(receipts.size)]
    val front = receiptAt(0)

    Box(
        modifier = modifier
            .padding(horizontal = 44.dp, vertical = 56.dp)
            .clearAndSetSemantics { contentDescription = "${front.label}, ${front.amount}, ${front.category}" },
        contentAlignment = Alignment.Center,
    ) {
        // Drawn bottom to top: the leaving back card, the front card moving back, the incoming card.
        if (receipts.size > 1) {
            ReceiptCard(receiptAt(-1), mix(BackPose, ExitPose, p), cardWidth, limeness = 0f, contentAlpha = 0f)
        }
        ReceiptCard(front, mix(FrontPose, BackPose, p), cardWidth,
            limeness = 1f - p, contentAlpha = (1f - p * 2f).coerceAtLeast(0f))
        if (receipts.size > 1 && p > 0f) {
            // Turns solid early, while still below the stack, so nothing shows through it as it lands.
            val enterPose = mix(EnterPose, FrontPose, p).copy(alpha = (p * 6f).coerceAtMost(1f))
            ReceiptCard(receiptAt(1), enterPose, cardWidth, limeness = 1f, contentAlpha = 1f)
        }
    }
}

// ─── Card poses ──────────────────────────────────────────────
private data class CardPose(
    val x: Dp,
    val y: Dp,
    val rotation: Float,
    val scale: Float = 1f,
    val alpha: Float = 1f,
)

private val EnterPose = CardPose(30.dp, 120.dp, rotation = 8f, alpha = 0f)   // below the stack, so its fade-in never overlaps a card
private val FrontPose = CardPose(14.dp, 14.dp, rotation = 2.5f)
private val BackPose  = CardPose((-22).dp, (-30).dp, rotation = -5f, scale = 0.97f)
private val ExitPose  = CardPose((-40).dp, (-52).dp, rotation = -9f, scale = 0.94f, alpha = 0f)

private fun mix(from: CardPose, to: CardPose, t: Float) = CardPose(
    x = lerp(from.x, to.x, t),
    y = lerp(from.y, to.y, t),
    rotation = from.rotation + (to.rotation - from.rotation) * t,
    scale = from.scale + (to.scale - from.scale) * t,
    alpha = from.alpha + (to.alpha - from.alpha) * t,
)

// ─── Single card ─────────────────────────────────────────────
@Composable
private fun ReceiptCard(
    data: ReceiptCardData,
    pose: CardPose,
    width: Dp,
    limeness: Float,
    contentAlpha: Float,
) {
    val fill = lerp(MaterialTheme.colorScheme.surface, AccentLime, limeness)

    Column(
        modifier = Modifier
            .graphicsLayer {
                translationX = pose.x.toPx()
                translationY = pose.y.toPx()
                rotationZ = pose.rotation
                scaleX = pose.scale
                scaleY = pose.scale
                alpha = pose.alpha
            }
            .size(width, width / 2.2f)
            .background(fill)
            .border(1.5.dp, MaterialTheme.colorScheme.onBackground)
            .padding(horizontal = 20.dp, vertical = 16.dp)
            // Fades only the text; background and border above are drawn before this layer.
            .graphicsLayer { alpha = contentAlpha },
        verticalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            ReceiptMono(data.label)
            ReceiptMono(data.date)
        }
        Text(
            text = data.amount,
            style = MaterialTheme.typography.headlineLarge.copy(
                fontSize = 40.sp,
                lineHeight = 44.sp,
                letterSpacing = (-0.02).sp * 40,
            ),
            color = LightInk,
        )
        ReceiptMono(data.category)
    }
}

@Composable
private fun ReceiptMono(text: String) {
    Text(
        text = text.uppercase(),
        style = TextStyle(
            fontFamily = FontFamily.Monospace,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.12.sp * 12,
            color = LightInk,
        ),
    )
}

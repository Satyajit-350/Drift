package com.finance.drift.presentation.widgets

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.addPathNodes
import androidx.compose.ui.unit.dp

/**
 * Created by Satyajit on 03/05/26
 *
 * DriftIcons — custom vector icons matching the design's line-icon set.
 * All icons are 24×24dp, 1.8px stroke, round caps/joins, no fill.
 *
 * SVG paths mirror the primitives.jsx Icon definitions exactly.
 */
object DriftIcons {

    /** Home — house outline with interior floor line. */
    val Home: ImageVector by lazy {
        icon(
            name = "Home",
            path = "M3 11 L12 4 L21 11 L21 20 A1 1 0 0 1 20 21 L15 21 L15 14 L9 14 L9 21 L4 21 A1 1 0 0 1 3 20 Z",
        )
    }

    /** Stats — four vertical bars of increasing height + baseline. */
    val Stats: ImageVector by lazy {
        icon(
            name = "Stats",
            path = "M4 19 L4 9 M10 19 L10 5 M16 19 L16 12 M2 19 L22 19",
        )
    }

    /** Plus — cross for the FAB add button. */
    val Plus: ImageVector by lazy {
        icon(
            name = "Plus",
            path = "M12 5 L12 19 M5 12 L19 12",
            strokeWidth = 2f,
        )
    }

    /** Split — two diverging arrows (top-right + bottom-left). */
    val Split: ImageVector by lazy {
        icon(
            name = "Split",
            path = "M16 3 L21 3 L21 8 M21 3 L14 10 M8 21 L3 21 L3 16 M3 21 L10 14 M14 14 L21 21",
        )
    }

    /** Settings — gear / cog outline. */
    val Settings: ImageVector by lazy {
        icon(
            name = "Settings",
            // Circle centre + outer cog path
            path = "M12 15 A3 3 0 1 0 12 9 A3 3 0 0 0 12 15 Z " +
                   "M19.1 13.3 L20.9 14.4 L18.9 17.8 L16.9 16.9 " +
                   "A7 7 0 0 1 15.3 17.9 L15 20 L11 20 L10.7 17.9 " +
                   "A7 7 0 0 1 9.1 16.9 L7.1 17.8 L5.1 14.4 L6.9 13.3 " +
                   "A7 7 0 0 1 6.9 10.7 L5.1 9.6 L7.1 6.2 L9.1 7.1 " +
                   "A7 7 0 0 1 10.7 6.1 L11 4 L15 4 L15.3 6.1 " +
                   "A7 7 0 0 1 16.9 7.1 L18.9 6.2 L20.9 9.6 L19.1 10.7 " +
                   "A7 7 0 0 1 19.1 13.3 Z",
        )
    }

    /** Bell — notification bell. */
    val Bell: ImageVector by lazy {
        icon(
            name = "Bell",
            path = "M6 8 A6 6 0 0 1 18 8 C18 15 21 17 21 17 L3 17 C3 17 6 15 6 8 Z M10 21 A2 2 0 0 0 14 21",
        )
    }

    /** Back arrow — chevron pointing left. */
    val ArrowLeft: ImageVector by lazy {
        icon(name = "ArrowLeft", path = "M19 12 L5 12 M11 5 L4 12 L11 19")
    }

    /** Forward arrow — pointing right. */
    val ArrowRight: ImageVector by lazy {
        icon(name = "ArrowRight", path = "M5 12 L19 12 M13 5 L20 12 L13 19")
    }

    /** Close / X. */
    val Close: ImageVector by lazy {
        icon(name = "Close", path = "M6 6 L18 18 M18 6 L6 18")
    }

    /** Check / tick. */
    val Check: ImageVector by lazy {
        icon(name = "Check", path = "M4 12 L9 17 L20 6", strokeWidth = 2.5f)
    }

    /** Mic — microphone. */
    val Mic: ImageVector by lazy {
        icon(
            name = "Mic",
            path = "M12 3 A3 3 0 0 1 15 6 L15 12 A3 3 0 0 1 9 12 L9 6 A3 3 0 0 1 12 3 Z " +
                   "M5 11 A7 7 0 0 0 19 11 M12 18 L12 21",
        )
    }

    /** Edit / pencil. */
    val Edit: ImageVector by lazy {
        icon(name = "Edit", path = "M14 4 L20 10 L8 22 L2 22 L2 16 Z")
    }

    /** Trash / delete. */
    val Trash: ImageVector by lazy {
        icon(
            name = "Trash",
            path = "M3 6 L21 6 M8 6 L8 4 A2 2 0 0 1 16 4 L16 6 " +
                   "M5 6 L6 20 A2 2 0 0 0 8 22 L16 22 A2 2 0 0 0 18 20 L19 6",
        )
    }
}

// ─── private builder ───────────────────────────────────────────
private fun icon(
    name: String,
    path: String,
    strokeWidth: Float = 1.8f,
): ImageVector = ImageVector.Builder(
    name = name,
    defaultWidth = 24.dp,
    defaultHeight = 24.dp,
    viewportWidth = 24f,
    viewportHeight = 24f,
).apply {
    addPath(
        pathData = addPathNodes(path),
        fill = SolidColor(Color.Transparent),
        stroke = SolidColor(Color.Black),   // tinted at call-site via Icon(tint=)
        strokeLineWidth = strokeWidth,
        strokeLineCap = StrokeCap.Round,
        strokeLineJoin = StrokeJoin.Round,
    )
}.build()

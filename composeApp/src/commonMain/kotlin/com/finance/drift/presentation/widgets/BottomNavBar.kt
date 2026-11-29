package com.finance.drift.presentation.widgets

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.QueryStats
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.VerticalSplit
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Created by Satyajit on 03/05/26
 *
 * BottomNavBar — floating bottom navigation with a raised lime FAB.
 *
 * Fixes applied vs original:
 *   • Pill shadow uses roundedHardShadow(28.dp) so corners match the nav shape
 *   • FAB shadow uses circleHardShadow() so it follows the circle exactly
 *   • Real vector icons from DriftIcons instead of emoji characters
 */

enum class NavDestination {
    Home, Stats, Add, Split, Settings
}

private val NAV_PILL_RADIUS = 28.dp
private val FAB_SIZE = 52.dp

@Composable
fun BottomNavBar(
    current: NavDestination,
    onSelect: (NavDestination) -> Unit,
    modifier: Modifier = Modifier,
    isDark: Boolean = MaterialTheme.colorScheme.background.luminance() < 0.1f,
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val pillShape = RoundedCornerShape(NAV_PILL_RADIUS)

    val navBg = if (isDark)
        Color(0xFF141412).copy(alpha = 0.85f)
    else
        Color.White.copy(alpha = 0.85f)

    Row(
        modifier = modifier
            .fillMaxWidth()
            .roundedHardShadow(color = borderColor, cornerRadius = NAV_PILL_RADIUS, offsetX = 3.dp, offsetY = 3.dp)
            .clip(pillShape)
            .background(navBg)
            .border(width = 1.5.dp, color = borderColor, shape = pillShape)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        NavTab(
            label = "Home",
            icon = Icons.Rounded.Home,
            isActive = current == NavDestination.Home,
            activeColor = MaterialTheme.colorScheme.onBackground,
            inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant,
            onClick = { onSelect(NavDestination.Home) },
        )

        NavTab(
            label = "Stats",
            icon = Icons.Rounded.QueryStats,
            isActive = current == NavDestination.Stats,
            activeColor = MaterialTheme.colorScheme.onBackground,
            inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant,
            onClick = { onSelect(NavDestination.Stats) },
        )

        // FAB — raised lime circle
        FabButton(
            borderColor = borderColor,
            fabColor = MaterialTheme.colorScheme.primary,
            iconTint = MaterialTheme.colorScheme.onBackground,
            onClick = { onSelect(NavDestination.Add) },
        )

        NavTab(
            label = "Split",
            icon = Icons.Rounded.VerticalSplit,
            isActive = current == NavDestination.Split,
            activeColor = MaterialTheme.colorScheme.onBackground,
            inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant,
            onClick = { onSelect(NavDestination.Split) },
        )

        NavTab(
            label = "Settings",
            icon = Icons.Rounded.Settings,
            isActive = current == NavDestination.Settings,
            activeColor = MaterialTheme.colorScheme.onBackground,
            inactiveColor = MaterialTheme.colorScheme.onSurfaceVariant,
            onClick = { onSelect(NavDestination.Settings) },
        )
    }
}

// ─── NavTab ──────────────────────────────────────────────────
@Composable
private fun NavTab(
    label: String,
    icon: ImageVector,
    isActive: Boolean,
    activeColor: Color,
    inactiveColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val tint = if (isActive) activeColor else inactiveColor

    Column(
        modifier = modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = tint,
            modifier = Modifier.size(22.dp),
        )
        Text(
            text = label.uppercase(),
            style = MaterialTheme.typography.labelSmall.copy(
                fontFamily = FontFamily.Monospace,
                fontSize = 9.sp,
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.Medium,
                letterSpacing = 0.08.sp * 10,
            ),
            color = tint,
        )
    }
}

// ─── FAB ─────────────────────────────────────────────────────
@Composable
private fun FabButton(
    borderColor: Color,
    fabColor: Color,
    iconTint: Color,
    onClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .size(FAB_SIZE)
            .offset(y = (-8).dp)
            // Circle shadow — follows the circle shape exactly
            .circleHardShadow(color = borderColor, offsetX = 2.dp, offsetY = 2.dp)
            .clip(CircleShape)
            .background(fabColor, CircleShape)
            .border(width = 1.5.dp, color = borderColor, shape = CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            imageVector = Icons.Rounded.Add,
            contentDescription = "Add expense",
            tint = iconTint,
            modifier = Modifier.size(26.dp),
        )
    }
}

private fun Color.luminance(): Float =
    0.2126f * red + 0.7152f * green + 0.0722f * blue

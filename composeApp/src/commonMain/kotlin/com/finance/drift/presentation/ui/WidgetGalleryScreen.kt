package com.finance.drift.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.finance.drift.presentation.model.BarEntry
import com.finance.drift.presentation.model.DonutSegment
import com.finance.drift.presentation.model.ExpenseCategories
import com.finance.drift.presentation.model.SampleExpenses
import com.finance.drift.presentation.widgets.AppBackground
import com.finance.drift.presentation.widgets.BalanceHeroCard
import com.finance.drift.presentation.widgets.BarChart
import com.finance.drift.presentation.widgets.BottomNavBar
import com.finance.drift.presentation.widgets.BrutBadge
import com.finance.drift.presentation.widgets.BrutButton
import com.finance.drift.presentation.widgets.BrutCard
import com.finance.drift.presentation.widgets.BrutCardAccent
import com.finance.drift.presentation.widgets.BrutCardInk
import com.finance.drift.presentation.widgets.BrutIconButton
import com.finance.drift.presentation.widgets.BrutLabel
import com.finance.drift.presentation.widgets.CategoryProgressRow
import com.finance.drift.presentation.widgets.DonutChart
import com.finance.drift.presentation.widgets.ExpenseRow
import com.finance.drift.presentation.widgets.GlassCardThemed
import com.finance.drift.presentation.widgets.NavDestination
import com.finance.drift.presentation.widgets.QuickLogGrid
import com.finance.drift.presentation.widgets.ReceiptCardData
import com.finance.drift.presentation.widgets.MicPulse
import com.finance.drift.presentation.widgets.BrutCheckbox
import com.finance.drift.presentation.widgets.BrutSegmentedTabs
import com.finance.drift.presentation.widgets.DriftTextField
import com.finance.drift.presentation.widgets.DriftTextFieldType
import com.finance.drift.presentation.widgets.StrengthMeter
import com.finance.drift.presentation.widgets.TextDivider
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Mail
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Search
import com.finance.drift.presentation.widgets.ReceiptStack
import com.finance.drift.presentation.widgets.SectionHeader
import com.finance.drift.presentation.widgets.SmartSuggestionBanner
import com.finance.drift.presentation.widgets.hardShadow

/**
 * Created by Satyajit on 03/05/26
 *
 * WidgetGalleryScreen — scrollable showcase of every widget in the
 * presentation/widgets library. Run this as your App() content to
 * visually verify all components against the design spec.
 *
 * Usage — wire into App.kt temporarily:
 *   DriftTheme {
 *       WidgetGalleryScreen()
 *   }
 */
@Composable
fun WidgetGalleryScreen() {
    var activeNav by remember { mutableStateOf(NavDestination.Home) }
    var showBanner by remember { mutableStateOf(true) }

    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.1f

    AppBackground(isDark = isDark) {
        Box(modifier = Modifier.fillMaxSize()) {

            // ── Scrollable content ───────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(start = 16.dp, end = 16.dp, top = 24.dp, bottom = 100.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp),
            ) {

                // ── Section 0 · Page title ───────────────────────
                Column {
                    Text(
                        text = "DRIFT / WIDGETS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = FontFamily.Monospace,
                            fontSize = 10.sp,
                            letterSpacing = 0.12.sp * 10,
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = "Component\nGallery",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 38.sp,
                            letterSpacing = (-0.03).sp,
                            lineHeight = 42.sp,
                        ),
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }

                // ── Section 1 · Labels & Badges ──────────────────
                GallerySection(title = "01 · LABELS & BADGES") {
                    BrutLabel(text = "SPENT TODAY")
                    Spacer(Modifier.height(8.dp))
                    BrutLabel(text = "TOP CATEGORIES · APR",
                        color = MaterialTheme.colorScheme.onBackground)
                    Spacer(Modifier.height(12.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BrutBadge(text = "↑ 12%",
                            background = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onBackground)
                        BrutBadge(text = "● LISTENING",
                            background = MaterialTheme.colorScheme.primary)
                        BrutBadge(text = "5 NEW")
                        BrutBadge(text = "PRO",
                            background = MaterialTheme.colorScheme.tertiary,
                            contentColor = MaterialTheme.colorScheme.onBackground)
                    }
                    Spacer(Modifier.height(12.dp))
                    SectionHeader(
                        title = "TODAY · RECENT",
                        trailingText = "VIEW ALL →",
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                // ── Section 2 · Glass Card ────────────────────────
                GallerySection(title = "02 · GLASS CARD") {
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 20.dp,
                    ) {
                        Column {
                            BrutLabel(text = "GLASS SURFACE")
                            Spacer(Modifier.height(8.dp))
                            Text(
                                "Semi-transparent frosted card. Sits over the AppBackground gradient blobs to create depth.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                    Spacer(Modifier.height(8.dp))
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 16.dp,
                        intense = true,
                    ) {
                        BrutLabel(text = "INTENSE VARIANT — higher opacity")
                    }
                }

                // ── Section 3 · Brutalist Cards ───────────────────
                GallerySection(title = "03 · BRUT CARDS") {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BrutCard(
                            modifier = Modifier.weight(1f),
                            contentPadding = 14.dp,
                        ) {
                            Column {
                                BrutLabel(text = "SURFACE")
                                Text("Default",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground)
                            }
                        }
                        BrutCardAccent(
                            modifier = Modifier.weight(1f),
                            contentPadding = 14.dp,
                        ) {
                            Column {
                                BrutLabel(text = "PRIMARY")
                                Text("Lime accent",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onBackground)
                            }
                        }
                        BrutCardInk(
                            modifier = Modifier.weight(1f),
                            contentPadding = 14.dp,
                        ) {
                            Column {
                                BrutLabel(text = "INK",
                                    color = MaterialTheme.colorScheme.background.copy(alpha = 0.6f))
                                Text("Dark",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.background)
                            }
                        }
                    }
                }

                // ── Section 4 · Buttons ───────────────────────────
                GallerySection(title = "04 · BUTTONS") {
                    BrutButton(
                        text = "PRIMARY · SIGN IN",
                        primary = true,
                        full = true,
                        onClick = {},
                    )
                    Spacer(Modifier.height(8.dp))
                    BrutButton(
                        text = "SECONDARY · RETRY",
                        full = true,
                        onClick = {},
                    )
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BrutButton(
                            text = "CONFIRM",
                            primary = true,
                            modifier = Modifier.weight(2f),
                            onClick = {},
                        )
                        BrutButton(
                            text = "CANCEL",
                            modifier = Modifier.weight(1f),
                            onClick = {},
                        )
                    }
                    Spacer(Modifier.height(8.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BrutIconButton(onClick = {}) { Text("←", fontSize = 18.sp) }
                        BrutIconButton(onClick = {}) { Text("✕", fontSize = 16.sp) }
                        BrutIconButton(onClick = {}) { Text("✎", fontSize = 16.sp) }
                    }
                }

                // ── Section 5 · Balance Hero Card ─────────────────
                GallerySection(title = "05 · BALANCE HERO CARD") {
                    BalanceHeroCard(
                        spentToday    = 633,
                        dailyBudget   = 1000,
                        weekTotal     = 3863,
                        monthTotal    = 14520,
                        percentChange = "↑ 12%",
                        isDark        = isDark,
                        modifier      = Modifier.fillMaxWidth(),
                    )
                }

                // ── Section 6 · Quick Log Grid ────────────────────
                GallerySection(title = "06 · QUICK LOG GRID") {
                    QuickLogGrid(
                        onSpeak  = {},
                        onType   = {},
                        onSnap   = {},
                        onRepeat = {},
                        lastExpenseLabel = "₹280 · LUNCH",
                        modifier = Modifier.fillMaxWidth(),
                    )
                }

                // ── Section 7 · Smart Suggestion Banner ───────────
                GallerySection(title = "07 · SMART SUGGESTION BANNER") {
                    if (showBanner) {
                        SmartSuggestionBanner(
                            merchant  = "Zomato",
                            amountInr = 420,
                            onLog     = { showBanner = false },
                            onDismiss = { showBanner = false },
                        )
                    } else {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .border(1.5.dp, MaterialTheme.colorScheme.outline)
                                .padding(16.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            BrutLabel(text = "BANNER DISMISSED — RESTART TO SEE")
                        }
                    }
                }

                // ── Section 8 · Expense Rows ──────────────────────
                GallerySection(title = "08 · EXPENSE ROWS") {
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 4.dp,
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp)) {
                            SampleExpenses.take(4).forEachIndexed { i, exp ->
                                ExpenseRow(
                                    expense = exp,
                                    showDivider = i < 3,
                                    onClick = {},
                                )
                            }
                        }
                    }
                }

                // ── Section 9 · Bar Chart ─────────────────────────
                GallerySection(title = "09 · BAR CHART") {
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 16.dp,
                    ) {
                        Column {
                            SectionHeader(
                                title = "THIS WEEK",
                                trailingText = "AVG ₹540/DAY",
                                modifier = Modifier.fillMaxWidth(),
                            )
                            Spacer(Modifier.height(12.dp))
                            BarChart(
                                entries = listOf(
                                    BarEntry("M", 320f),
                                    BarEntry("T", 540f),
                                    BarEntry("W", 220f),
                                    BarEntry("T", 760f),
                                    BarEntry("F", 410f),
                                    BarEntry("S", 980f),
                                    BarEntry("S", 633f, isHighlighted = true),
                                ),
                                height = 120.dp,
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }

                // ── Section 10 · Donut Chart ──────────────────────
                GallerySection(title = "10 · DONUT CHART") {
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 20.dp,
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            DonutChart(
                                segments = listOf(
                                    DonutSegment("Food",      4200f, Color(0xFFFF5B1F)),
                                    DonutSegment("Transport", 2800f, Color(0xFF7C5CFF)),
                                    DonutSegment("Shopping",  2300f, Color(0xFFC8FF3E)),
                                    DonutSegment("Bills",     1900f, Color(0xFF22D3EE)),
                                    DonutSegment("Fun",       1620f, Color(0xFFF472B6)),
                                    DonutSegment("Health",    1700f, Color(0xFF34D399)),
                                ),
                                size         = 170.dp,
                                centerLabel  = "₹14.5k",
                                centerSubLabel = "TOTAL SPENT",
                            )
                            Spacer(Modifier.height(16.dp))
                            // Legend
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                listOf(
                                    "Food" to Color(0xFFFF5B1F),
                                    "Transport" to Color(0xFF7C5CFF),
                                    "Shopping" to Color(0xFFC8FF3E),
                                ).forEach { (label, color) ->
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp),
                                        modifier = Modifier.weight(1f),
                                    ) {
                                        Box(Modifier.size(10.dp)
                                            .background(color)
                                            .border(1.dp, MaterialTheme.colorScheme.outline))
                                        Text(label,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }

                // ── Section 12 · Receipt Stack ───────────────────
                GallerySection(title = "14 · TEXT FIELDS") {
                    TextFieldShowcase()
                }

                GallerySection(title = "13 · MIC PULSE") {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        MicPulse(onClick = {})
                    }
                }

                GallerySection(title = "12 · RECEIPT STACK") {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        ReceiptStack(
                            receipts = listOf(
                                ReceiptCardData("RECEIPT 042", "₹450", "26·04", "FOOD · LUNCH"),
                                ReceiptCardData("RECEIPT 043", "₹120", "26·04", "TRANSPORT · AUTO"),
                                ReceiptCardData("RECEIPT 044", "₹1,299", "27·04", "SHOPPING · SHOES"),
                                ReceiptCardData("RECEIPT 045", "₹349", "27·04", "FUN · MOVIES"),
                            ),
                        )
                    }
                }

                // ── Section 11 · Category Progress Rows ──────────
                GallerySection(title = "11 · CATEGORY PROGRESS") {
                    GlassCardThemed(
                        modifier = Modifier.fillMaxWidth(),
                        contentPadding = 14.dp,
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            CategoryProgressRow(
                                emoji = "🍕", label = "Food",
                                amountInr = 4200, fraction = 0.84f,
                                barColor = MaterialTheme.colorScheme.primary,
                            )
                            CategoryProgressRow(
                                emoji = "🚇", label = "Transport",
                                amountInr = 2860, fraction = 0.57f,
                                barColor = Color(0xFF9B82FF),
                            )
                            CategoryProgressRow(
                                emoji = "🛍", label = "Shopping",
                                amountInr = 1940, fraction = 0.32f,
                                barColor = Color(0xFFFF7A4D),
                            )
                        }
                    }
                }

                // ── Bottom padding for nav bar ────────────────────
                Spacer(Modifier.height(16.dp))
            }

            // ── Fixed Bottom Nav ─────────────────────────────────
            BottomNavBar(
                current  = activeNav,
                onSelect = { activeNav = it },
                isDark   = isDark,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 16.dp, end = 16.dp, bottom = 22.dp),
            )
        }
    }
}

// ─────────────────────────────────────────────────────────
//  Gallery section wrapper — dashed rule + bold section title
// ─────────────────────────────────────────────────────────
@Composable
private fun GallerySection(
    title: String,
    content: @Composable () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        // Section divider chip
        Box(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.onBackground)
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = FontFamily.Monospace,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.10.sp * 10,
                ),
                color = MaterialTheme.colorScheme.background,
            )
        }
        content()
    }
}

private fun Color.luminance(): Float =
    0.2126f * red + 0.7152f * green + 0.0722f * blue

/** Every DriftTextField configuration, plus the other form widgets used on the auth screens. */
@Composable
private fun TextFieldShowcase() {
    var tab by remember { mutableStateOf(0) }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("arjun@spend.app") }
    var password by remember { mutableStateOf("Drift2026xy") }
    var search by remember { mutableStateOf("lunch") }
    var amount by remember { mutableStateOf("450") }
    var phone by remember { mutableStateOf("") }
    var checked by remember { mutableStateOf(true) }

    GlassCardThemed(modifier = Modifier.fillMaxWidth(), contentPadding = 16.dp) {
        Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
            BrutSegmentedTabs(listOf("SIGN IN", "SIGN UP"), tab, { tab = it })
            DriftTextField(name, { name = it }, label = "NAME · PLACEHOLDER", placeholder = "Arjun Verma", type = DriftTextFieldType.Name)
            DriftTextField(email, { email = it }, label = "EMAIL · LEADING ICON", type = DriftTextFieldType.Email, leadingIcon = Icons.Outlined.Mail)
            DriftTextField(password, { password = it }, label = "PASSWORD · EYE TOGGLE", type = DriftTextFieldType.Password, leadingIcon = Icons.Outlined.Lock)
            StrengthMeter(filled = 3, label = "STRONG · ${password.length} CHARS")
            DriftTextField(
                search, { search = it }, placeholder = "Search expenses",
                leadingIcon = Icons.Outlined.Search, trailingIcon = Icons.Outlined.Close,
                trailingIconDescription = "Clear", onTrailingIconClick = { search = "" },
            )
            DriftTextField(amount, { amount = it }, label = "NUMBER · PREFIX · MAX 7", type = DriftTextFieldType.Number, prefix = "₹", maxLength = 7, helperText = "DIGITS ONLY")
            DriftTextField(phone, { phone = it }, label = "PHONE · TRAILING ICON", type = DriftTextFieldType.Phone, trailingIcon = Icons.Outlined.Phone, placeholder = "+91")
            DriftTextField("arjun@", {}, label = "ERROR", type = DriftTextFieldType.Email, errorText = "Enter a valid email.")
            DriftTextField("Read only", {}, label = "DISABLED", leadingIcon = Icons.Outlined.Person, enabled = false)
            TextDivider("OR")
            Row(verticalAlignment = Alignment.CenterVertically) {
                BrutCheckbox(checked, { checked = it })
                Text("  Checkbox", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
            }
        }
    }
}

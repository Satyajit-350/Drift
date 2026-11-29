package com.finance.drift.presentation.model

/**
 * Created by Satyajit on 03/05/26
 *
 * Single expense entry shown in lists and detail screens.
 */

data class ExpenseItem(
    val id: Int,
    val categoryId: String,
    val label: String,
    val amountInr: Int,
    val timeLabel: String,           // e.g. "1:42 PM", "Yesterday"
    val note: String? = null,
    val paymentMethod: String? = null,
)

/** Sample data matching the design — replace with real DB/API data. */
val SampleExpenses = listOf(
    ExpenseItem(1, "food",      "Lunch · Veg thali",       280, "1:42 PM",   "Office canteen", "UPI"),
    ExpenseItem(2, "transport", "Metro · Indiranagar",      60,  "10:15 AM",  null,             "Card"),
    ExpenseItem(3, "shopping",  "Decathlon · Socks",       449, "Yesterday",  null,             "UPI"),
    ExpenseItem(4, "bills",     "Airtel Recharge",         299, "Yesterday",  null,             "UPI"),
    ExpenseItem(5, "fun",       "PVR · Inception",         480, "2 days ago", null,             "Card"),
    ExpenseItem(6, "food",      "Coffee · Blue Tokai",     220, "2 days ago", null,             "Cash"),
    ExpenseItem(7, "health",    "Apollo Pharmacy",         645, "3 days ago", null,             "UPI"),
)

/** Single bar entry for the chart widgets. */
data class BarEntry(
    val label: String,
    val value: Float,
    val isHighlighted: Boolean = false,
)

/** Single segment for the donut chart. */
data class DonutSegment(
    val label: String,
    val value: Float,
    val color: androidx.compose.ui.graphics.Color,
)

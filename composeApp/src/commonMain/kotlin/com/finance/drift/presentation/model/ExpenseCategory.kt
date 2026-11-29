package com.finance.drift.presentation.model

import androidx.compose.ui.graphics.Color

/**
 * Created by Satyajit on 03/05/26
 *
 * Expense category definition — mirrors the SPEND_CATS design tokens.
 */

data class ExpenseCategory(
    val id: String,
    val label: String,
    val emoji: String,
    val color: Color,
)

val ExpenseCategories = listOf(
    ExpenseCategory("food",      "Food",      "🍜", Color(0xFFFF5B1F)),
    ExpenseCategory("transport", "Transport", "🚇", Color(0xFF7C5CFF)),
    ExpenseCategory("shopping",  "Shopping",  "🛍", Color(0xFFC8FF3E)),
    ExpenseCategory("bills",     "Bills",     "⚡️", Color(0xFF22D3EE)),
    ExpenseCategory("fun",       "Fun",       "🎬", Color(0xFFF472B6)),
    ExpenseCategory("health",    "Health",    "🩺", Color(0xFF34D399)),
    ExpenseCategory("other",     "Other",     "•",  Color(0xFF6B665C)),
)

fun categoryById(id: String): ExpenseCategory =
    ExpenseCategories.find { it.id == id } ?: ExpenseCategories.last()

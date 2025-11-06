package com.chargeback.models

import androidx.compose.ui.graphics.Color

data class Subscription(
    val id: String,
    val name: String,
    val amount: Double,
    val logoColor: Color,
    val logoText: String = "",
    val isUpcoming: Boolean = false
)


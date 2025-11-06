package com.chargeback.models

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter

data class Subscription(
    val id: String,
    val name: String,
    val amount: Double,
    val logoColor: Color,
    val logoText: String = "",
    val isUpcoming: Boolean = false,
    val image: Painter
)


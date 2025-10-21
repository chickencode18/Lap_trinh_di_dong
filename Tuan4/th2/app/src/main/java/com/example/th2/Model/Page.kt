package com.example.th2.Model

import androidx.annotation.DrawableRes

data class Page (
    val title: String,
    val description: String,
    @DrawableRes val imageRes: Int
)
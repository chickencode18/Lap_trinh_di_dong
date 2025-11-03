package com.example.bt1.Model

import androidx.annotation.DrawableRes
import com.example.bt1.R

sealed class BottomBarScreen(
    val route : String,
    val label : String,
    @DrawableRes val icon: Int
)
{
    object Quanly : BottomBarScreen(
        route = "quanly",
        label = "Quản lý",
        icon = R.drawable.home,
    )

    object DsSach : BottomBarScreen(
        route = "dssach",
        label = "Ds sách",
        icon = R.drawable.book
    )
    object SV : BottomBarScreen(
        route = "sv",
        label = "Sinh viên",
        icon = R.drawable.profile
    )
}


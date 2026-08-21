package com.example.thirtydays.data
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
data class Tip(
    val day : Int,
    @StringRes val titleRes : Int,
    @StringRes val descriptionRes: Int,
    @DrawableRes val imageRes : Int
)

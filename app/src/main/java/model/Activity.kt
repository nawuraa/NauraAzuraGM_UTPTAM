package model

import androidx.annotation.DrawableRes

data class Activity (
    val nama: String,
    val deskripsi: String,
    val durasi: Int,
    val manfaat: String,
    @DrawableRes val imageRes: Int
) {
}

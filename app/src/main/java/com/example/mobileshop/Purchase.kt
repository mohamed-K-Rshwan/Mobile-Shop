package com.example.mobileshop

data class Purchase(
    val name: String = "",
    val price: Double = 0.0,
    val quantity: Int = 1,
    val date: String = "",
    val imageResId: Int = android.R.drawable.ic_menu_gallery
) {
    val total: Double get() = price * quantity
}
package com.pretty.pnbeauty.model

//
data class Offer(
    val id: String,
    val title: String,
    val name: String,
    val imageUrl: String,
    val description: String,
    val discount: Int = 0,
    val formattedDate: String,
    val couponCode: String,
    val originalPrice: Int?,
    val discountedPrice: Int?,
    val usedCount: Int,
    val remainingCount: Int
)










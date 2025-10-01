package com.pretty.pnbeauty.model

data class Service(
    val id: String,
    val name: String,
    val description: String,
    val price: Double,
    val duration: Int = 30,
    val rating: Float,
    val imageUrl: String,
    val categoryId: String,
    val categoryName: String,
)
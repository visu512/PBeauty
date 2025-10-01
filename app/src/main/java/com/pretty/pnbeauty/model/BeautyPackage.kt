
package com.pretty.pnbeauty.model

import com.pretty.pnbeauty.screen.PackageItem
import java.util.Date

data class BeautyPackage(
    val id: String,
    val name: String,
    val description: String,
    val imageUrl: String,
    val price: Double,
    val rating: Float,
    val createdAt: Date?,
    val itemsCount: Int,
    val maxServices: Int,
    val items: List<PackageItem>

)





package com.godlike.rentism.models

data class Listing(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val creatorId:String = "",
    val price: Float = 0.0f,
    val imageUrls: List<String> = emptyList()
)
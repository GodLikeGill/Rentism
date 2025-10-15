package com.godlike.rentism.models

data class User (
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val favorites: List<String> = emptyList(),
    val imageUrl: String = ""
)
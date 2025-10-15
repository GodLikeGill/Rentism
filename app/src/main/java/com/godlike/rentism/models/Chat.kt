package com.godlike.rentism.models

data class Message(
    val senderId: String = "",
    val receiverId: String = "",
    val message: String = "",
    val timestamp: Long = System.currentTimeMillis()
)

data class Chat(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = ""
)
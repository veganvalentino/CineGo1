package com.example.cinemabookingapp

data class ChatMessage(
    val message: String,
    val isUser: Boolean // True = Pesan Kita (Kanan), False = Pesan Bot (Kiri)
)
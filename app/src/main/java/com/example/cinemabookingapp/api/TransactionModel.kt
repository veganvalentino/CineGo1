package com.example.cinemabookingapp.api

data class TransactionModel(
    val id: String,
    val movie_title: String,
    val total_price: Int,
    val payment_method: String,
    val created_at: String
)
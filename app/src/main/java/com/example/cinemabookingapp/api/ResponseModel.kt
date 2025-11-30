package com.example.cinemabookingapp.api

import com.google.gson.annotations.SerializedName

data class ResponseModel(
    val success: Boolean,
    val message: String,

    // Data User (Saat Login)
    val data: UserData? = null,

    // OTP (Saat Login/Register)
    val otp_simulasi: Int? = null,

    // Riwayat Tiket (Saat buka menu Tiket)
    val history: ArrayList<TransactionModel>? = null,

    // Daftar Kursi Laku (Saat buka menu Pilih Kursi)
    val booked_seats: ArrayList<String>? = null
)

// UserData boleh tetap disini atau dipisah, tidak masalah
data class UserData(
    val id: String,
    val nama: String,
    val email: String
)


package com.example.cinemabookingapp.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // Pastikan IP ini benar (10.0.2.2 untuk emulator)
    private const val BASE_URL = "http://10.0.2.2/cinema_api/"

    val instance: ApiService by lazy {

        // 1. Buat "CCTV" (Logging Interceptor)
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY) // Rekam semua isi pesan

        // 2. Pasang CCTV ke Client
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        // 3. Masukkan Client ke Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(client) // <-- Ini bagian pentingnya
            .build()

        retrofit.create(ApiService::class.java)
    }
}
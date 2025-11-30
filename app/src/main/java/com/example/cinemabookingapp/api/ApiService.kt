package com.example.cinemabookingapp.api

import retrofit2.Call
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.POST

interface ApiService {

    @FormUrlEncoded
    @POST("login.php")
    fun login(
        @Field("email") email: String,
        @Field("password") pass: String
    ): Call<ResponseModel>

    @FormUrlEncoded
    @POST("register.php")
    fun register(
        @Field("nama") nama: String,
        @Field("email") email: String,
        @Field("password") pass: String
    ): Call<ResponseModel>

    @FormUrlEncoded
    @POST("verify_otp.php")
    fun verifyOtp(
        @Field("email") email: String,
        @Field("otp_code") otp: String
    ): Call<ResponseModel>

    // --- FITUR TRANSAKSI ---

    @FormUrlEncoded
    @POST("checkout.php")
    fun checkout(
        @Field("email") email: String,
        @Field("movie_title") movie: String,
        @Field("total_price") price: Int,
        @Field("payment_method") method: String,
        @Field("seats") seats: String // <-- WAJIB ADA (Kirim string "A1,A2")
    ): Call<ResponseModel>

    @FormUrlEncoded
    @POST("get_tickets.php")
    fun getTickets(
        @Field("email") email: String
    ): Call<ResponseModel>

    @FormUrlEncoded
    @POST("get_seats.php")
    fun getBookedSeats(
        @Field("movie_title") movie: String
    ): Call<ResponseModel>
}
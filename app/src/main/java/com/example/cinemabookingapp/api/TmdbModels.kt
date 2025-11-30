package com.example.cinemabookingapp.api

import com.google.gson.annotations.SerializedName

// Wadah utama respon TMDB
data class MovieResponse(
    val results: List<Movie>
)

// Data detail per film
data class Movie(
    val id: Int,

    @SerializedName("title")
    val title: String,

    @SerializedName("poster_path")
    val posterPath: String?, // Bisa null jika tidak ada poster

    @SerializedName("overview")
    val overview: String,

    @SerializedName("vote_average")
    val rating: Double,

    @SerializedName("release_date")
    val releaseDate: String?,

    @SerializedName("genre_ids")
val genreIds: List<Int>?
)
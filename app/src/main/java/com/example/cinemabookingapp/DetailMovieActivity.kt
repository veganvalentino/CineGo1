package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class DetailMovieActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_movie)

        // --- 1. INISIALISASI SEMUA VIEW ---
        val imgHeader = findViewById<ImageView>(R.id.img_movie_header)
        val tvTitle = findViewById<TextView>(R.id.tv_movie_title)
        val tvDesc = findViewById<TextView>(R.id.tv_movie_desc) // Sinopsis
        val tvScore = findViewById<TextView>(R.id.tv_detail_score) // Bintang
        val tvYear = findViewById<TextView>(R.id.tv_detail_year) // Tahun
        val tvDuration = findViewById<TextView>(R.id.tv_detail_duration) // Durasi
        val tvGenre = findViewById<TextView>(R.id.tv_detail_genre) // Genre

        val btnBuy = findViewById<Button>(R.id.btn_buy_ticket)
        val btnBack = findViewById<ImageView>(R.id.btn_back)

        // --- 2. TANGKAP DATA DARI HOME (TMDB) ---
        val judul = intent.getStringExtra("EXTRA_JUDUL")
        val posterUrl = intent.getStringExtra("EXTRA_POSTER")
        val sinopsis = intent.getStringExtra("EXTRA_DESC")
        val rating = intent.getStringExtra("EXTRA_RATING") ?: "0.0"
        val date = intent.getStringExtra("EXTRA_DATE") ?: "2025-01-01" // Default jika kosong

        // --- 3. SET DATA KE LAYAR ---
        tvTitle.text = judul

        // Sinopsis: Jika kosong dari TMDB, isi pesan default
        tvDesc.text = if (sinopsis.isNullOrEmpty()) "Belum ada sinopsis untuk film ini." else sinopsis

        // Rating: Format ambil 1 angka di belakang koma
        tvScore.text = "⭐ $rating"

        // Tahun: Ambil 4 digit pertama dari tanggal (YYYY-MM-DD) -> YYYY
        tvYear.text = date.take(4)

        // Simulasi Data (Karena API List TMDB tidak menyediakan durasi & genre lengkap)
        tvDuration.text = "1j 55m"
        tvGenre.text = "Action, Drama, Sci-Fi"

        // Load Gambar Header
        if (posterUrl != null) {
            Glide.with(this).load(posterUrl).into(imgHeader)
        }

        // --- 4. NAVIGASI ---
        btnBack.setOnClickListener { finish() }

        btnBuy.setOnClickListener {
            val intent = Intent(this, SelectScheduleActivity::class.java)
            intent.putExtra("EXTRA_JUDUL", judul)
            intent.putExtra("EXTRA_POSTER", posterUrl)
            startActivity(intent)
        }
    }
}
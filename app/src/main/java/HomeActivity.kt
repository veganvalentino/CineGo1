package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemabookingapp.api.Movie
import com.example.cinemabookingapp.api.MovieResponse
import com.example.cinemabookingapp.api.TmdbClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    // --- GANTI DENGAN API KEY TMDB ASLI KAMU ---
    private val API_KEY = "28723c0094bd086e3613e9551ebae0bf"

    // Variabel Global
    private var allMoviesList = ArrayList<Movie>() // Cadangan data asli untuk filter
    private lateinit var movieAdapter: MovieAdapter
    private lateinit var upcomingAdapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // --- 1. SETUP RECYCLERVIEW (DAFTAR FILM) ---

        // A. Sedang Tayang (Now Playing)
        val rvNowPlaying = findViewById<RecyclerView>(R.id.rv_now_playing)
        rvNowPlaying.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        movieAdapter = MovieAdapter(arrayListOf()) // Kosong dulu
        rvNowPlaying.adapter = movieAdapter

        // B. Akan Datang (Upcoming)
        val rvUpcoming = findViewById<RecyclerView>(R.id.rv_upcoming)
        rvUpcoming.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        upcomingAdapter = MovieAdapter(arrayListOf())
        rvUpcoming.adapter = upcomingAdapter


        // --- 2. LOAD DATA DARI TMDB ---
        loadNowPlayingMovies()
        loadUpcomingMovies()


        // --- 3. SETUP FILTER GENRE ---
        val chipAction = findViewById<TextView>(R.id.chip_action)
        val chipHorror = findViewById<TextView>(R.id.chip_horror)
        val chipComedy = findViewById<TextView>(R.id.chip_comedy)
        val chipRomance = findViewById<TextView>(R.id.chip_romance)

        // Kode Genre TMDB: Action=28, Horror=27, Comedy=35, Romance=10749
        chipAction.setOnClickListener { filterMovieByGenre(28, "Action") }
        chipHorror.setOnClickListener { filterMovieByGenre(27, "Horror") }
        chipComedy.setOnClickListener { filterMovieByGenre(35, "Comedy") }
        chipRomance.setOnClickListener { filterMovieByGenre(10749, "Romance") }

        // Reset Filter (Klik Judul "Sedang Tayang" untuk reset)
        // FIX: Gunakan ID TextView judul, BUKAN ID RecyclerView
        // Pastikan di XML kamu TextView "Sedang Tayang" punya ID: tv_title_now_playing
        // Jika belum ada ID-nya, tambahkan di XML: android:id="@+id/tv_title_now_playing"
        val tvTitleNowPlaying = findViewById<TextView>(R.id.tv_title_now_playing)

        tvTitleNowPlaying?.setOnClickListener {
            movieAdapter.updateMovies(allMoviesList)
            Toast.makeText(this, "Semua Film", Toast.LENGTH_SHORT).show()
        }


        // --- 4. SETUP NAVIGASI (PINDAH HALAMAN) ---
        setupNavigation()
    }

    // --- FUNGSI LOAD DATA ---

    private fun loadNowPlayingMovies() {
        TmdbClient.instance.getNowPlaying(API_KEY).enqueue(object : Callback<MovieResponse> {
            override fun onResponse(call: Call<MovieResponse>, response: Response<MovieResponse>) {
                if (response.isSuccessful) {
                    val movies = response.body()?.results
                    if (movies != null) {
                        // Simpan ke cadangan utama
                        allMoviesList.clear()
                        allMoviesList.addAll(movies)

                        // Tampilkan ke layar
                        movieAdapter.updateMovies(allMoviesList)
                    }
                }
            }
            override fun onFailure(call: Call<MovieResponse>, t: Throwable) {
                Toast.makeText(this@HomeActivity, "Gagal load film", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun loadUpcomingMovies() {
        TmdbClient.instance.getUpcoming(API_KEY).enqueue(object : Callback<MovieResponse> {
            override fun onResponse(call: Call<MovieResponse>, response: Response<MovieResponse>) {
                if (response.isSuccessful) {
                    val movies = response.body()?.results
                    if (movies != null) {
                        upcomingAdapter.updateMovies(movies)
                    }
                }
            }
            override fun onFailure(call: Call<MovieResponse>, t: Throwable) {}
        })
    }

    // --- FUNGSI FILTER ---

    private fun filterMovieByGenre(genreId: Int, genreName: String) {
        // Filter list dari cadangan asli (allMoviesList)
        val filteredList = allMoviesList.filter { movie ->
            movie.genreIds?.contains(genreId) == true
        }

        if (filteredList.isEmpty()) {
            Toast.makeText(this, "Tidak ada film $genreName saat ini", Toast.LENGTH_SHORT).show()
        } else {
            movieAdapter.updateMovies(filteredList)
            Toast.makeText(this, "Kategori: $genreName", Toast.LENGTH_SHORT).show()
        }
    }

    // --- FUNGSI NAVIGASI ---

    private fun setupNavigation() {
        val navTicket = findViewById<LinearLayout>(R.id.nav_ticket_home)
        val navProfile = findViewById<LinearLayout>(R.id.nav_profile_home)
        val headerProfile = findViewById<LinearLayout>(R.id.header_profile_home)

        // Ke Halaman Tiket
        navTicket.setOnClickListener {
            val intent = Intent(this, TicketActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        // Ke Halaman Profil (Bawah)
        navProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
        }

        // Ke Halaman Profil (Atas)
        headerProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
    }
}
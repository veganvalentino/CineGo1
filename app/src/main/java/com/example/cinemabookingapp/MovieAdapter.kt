package com.example.cinemabookingapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cinemabookingapp.api.Movie

// UBAH 'val' MENJADI 'var' AGAR BISA DI-UPDATE
class MovieAdapter(private var movies: List<Movie>) : RecyclerView.Adapter<MovieAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val imgPoster: ImageView = view.findViewById(R.id.img_poster_tmdb)
        val tvTitle: TextView = view.findViewById(R.id.tv_title_tmdb)
        val tvRating: TextView = view.findViewById(R.id.tv_rating_tmdb)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_movie_tmdb, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val movie = movies[position]

        holder.tvTitle.text = movie.title
        holder.tvRating.text = "⭐ ${String.format("%.1f", movie.rating)}"

        // URL Dasar Gambar TMDB
        val baseUrlImage = "https://image.tmdb.org/t/p/w500"
        val fullPosterUrl = baseUrlImage + movie.posterPath

        // Load Gambar Pakai Glide
        Glide.with(holder.itemView.context)
            .load(fullPosterUrl)
            .placeholder(android.R.drawable.ic_menu_gallery) // Placeholder saat loading
            .error(android.R.drawable.stat_notify_error)     // Gambar jika error/link rusak
            .into(holder.imgPoster)

        // KLIK PINDAH KE DETAIL
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, DetailMovieActivity::class.java)

            // Kirim Data Film ke Halaman Detail
            intent.putExtra("EXTRA_JUDUL", movie.title)
            intent.putExtra("EXTRA_POSTER", fullPosterUrl)
            intent.putExtra("EXTRA_DESC", movie.overview)
            intent.putExtra("EXTRA_RATING", movie.rating.toString())
            intent.putExtra("EXTRA_DATE", movie.releaseDate)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = movies.size

    // --- FUNGSI BARU: UNTUK FILTER GENRE ---
    // Fungsi ini dipanggil dari HomeActivity untuk mengganti isi list film
    fun updateMovies(newMovies: List<Movie>) {
        this.movies = newMovies
        notifyDataSetChanged() // Memberitahu RecyclerView untuk refresh tampilan
    }
}
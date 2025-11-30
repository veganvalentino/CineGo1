package com.example.cinemabookingapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.GridLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class SelectScheduleActivity : AppCompatActivity() {

    private var selectedDate: String? = null
    private var selectedTime: String? = null
    private val dateViews = ArrayList<TextView>()
    private val timeViews = ArrayList<TextView>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_select_schedule)

        val btnBack = findViewById<ImageView>(R.id.btn_back_schedule)
        val tvTitle = findViewById<TextView>(R.id.tv_movie_title_schedule)
        val btnNext = findViewById<Button>(R.id.btn_next_seat)
        val layoutDates = findViewById<LinearLayout>(R.id.layout_dates)
        val gridTimes = findViewById<GridLayout>(R.id.grid_times)

        // --- 1. TERIMA DATA DARI DETAIL ---
        val judulFilm = intent.getStringExtra("EXTRA_JUDUL") ?: "Film"
        // vvv BAGIAN PENTING: TANGKAP URL GAMBAR vvv
        val posterFilm = intent.getStringExtra("EXTRA_POSTER")
        // ^^^ BAGIAN PENTING ^^^

        tvTitle.text = judulFilm

        // --- GENERATE TANGGAL ---
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("EEE\ndd", Locale("id", "ID"))
        val fullDateFormat = SimpleDateFormat("dd MMMM yyyy", Locale("id", "ID"))

        for (i in 0..6) {
            val dateStrDisplay = dateFormat.format(calendar.time)
            val dateStrFull = fullDateFormat.format(calendar.time)

            val tvDate = TextView(this)
            tvDate.text = dateStrDisplay
            tvDate.textSize = 14f
            tvDate.setTextColor(Color.WHITE)
            tvDate.gravity = Gravity.CENTER
            tvDate.setBackgroundResource(R.drawable.bg_schedule_selector)
            tvDate.setPadding(30, 20, 30, 20)

            val params = LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT)
            params.setMargins(0, 0, 16, 0)
            tvDate.layoutParams = params

            tvDate.setOnClickListener {
                resetSelection(dateViews)
                tvDate.isSelected = true
                selectedDate = dateStrFull
            }
            layoutDates.addView(tvDate)
            dateViews.add(tvDate)
            if (i == 0) tvDate.callOnClick()
            calendar.add(Calendar.DAY_OF_YEAR, 1)
        }

        // --- GENERATE JAM ---
        val times = listOf("10:30", "12:00", "13:30", "14:40", "16:10", "18:30", "19:45", "21:00")
        for (time in times) {
            val tvTime = TextView(this)
            tvTime.text = time
            tvTime.textSize = 14f
            tvTime.setTextColor(Color.WHITE)
            tvTime.gravity = Gravity.CENTER
            tvTime.setBackgroundResource(R.drawable.bg_schedule_selector)
            tvTime.setPadding(40, 20, 40, 20)
            val params = GridLayout.LayoutParams()
            params.setMargins(10, 10, 10, 10)
            tvTime.layoutParams = params

            tvTime.setOnClickListener {
                resetSelection(timeViews)
                tvTime.isSelected = true
                selectedTime = time
            }
            gridTimes.addView(tvTime)
            timeViews.add(tvTime)
        }

        // --- 2. OPER KE HALAMAN KURSI ---
        btnNext.setOnClickListener {
            if (selectedDate != null && selectedTime != null) {
                val intent = Intent(this, SeatSelectionActivity::class.java)

                intent.putExtra("EXTRA_JUDUL", judulFilm)
                intent.putExtra("EXTRA_JADWAL", "$selectedDate, Jam $selectedTime")
                // vvv BAGIAN PENTING: OPER URL GAMBAR KE KURSI vvv
                intent.putExtra("EXTRA_POSTER", posterFilm)
                // ^^^ BAGIAN PENTING ^^^

                startActivity(intent)
            } else {
                Toast.makeText(this, "Pilih tanggal & jam dulu!", Toast.LENGTH_SHORT).show()
            }
        }

        btnBack.setOnClickListener { finish() }
    }

    private fun resetSelection(views: ArrayList<TextView>) {
        for (view in views) {
            view.isSelected = false
        }
    }
}
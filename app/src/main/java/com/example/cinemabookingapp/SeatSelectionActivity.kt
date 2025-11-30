package com.example.cinemabookingapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemabookingapp.api.ResponseModel
import com.example.cinemabookingapp.api.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SeatSelectionActivity : AppCompatActivity() {

    var totalHarga = 0
    val hargaPerKursi = 50000
    private val selectedSeats = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_seat_selection)

        val tvTitle = findViewById<TextView>(R.id.tv_movie_title_seat)
        val tvTotal = findViewById<TextView>(R.id.tv_total_price)
        val btnCheckout = findViewById<Button>(R.id.btn_checkout)
        val btnBack = findViewById<ImageView>(R.id.btn_back_seat)

        // --- 1. TERIMA DATA DARI JADWAL ---
        val judulFilm = intent.getStringExtra("EXTRA_JUDUL") ?: "Unknown"
        val jadwalFilm = intent.getStringExtra("EXTRA_JADWAL") ?: ""
        // vvv BAGIAN PENTING: TANGKAP URL GAMBAR vvv
        val posterFilm = intent.getStringExtra("EXTRA_POSTER")
        // ^^^ BAGIAN PENTING ^^^

        tvTitle.text = judulFilm
        btnBack.setOnClickListener { finish() }

        // Panggil API Cek Kursi
        checkBookedSeats(judulFilm)

        // --- LOGIC KURSI (A1-C6) ---
        val seatIds = listOf(
            "A1", "A2", "A3", "A4", "A5", "A6",
            "B1", "B2", "B3", "B4", "B5", "B6",
            "C1", "C2", "C3", "C4", "C5", "C6"
        )

        for (seatName in seatIds) {
            val resId = resources.getIdentifier("seat$seatName", "id", packageName)
            val tvSeat = findViewById<TextView>(resId)

            tvSeat.setOnClickListener {
                if (tvSeat.tag == "BOOKED") {
                    Toast.makeText(this, "Kursi sudah terisi!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                if (selectedSeats.contains(seatName)) {
                    tvSeat.setBackgroundResource(R.drawable.seat_available)
                    selectedSeats.remove(seatName)
                    totalHarga -= hargaPerKursi
                } else {
                    tvSeat.setBackgroundResource(R.drawable.seat_selected)
                    selectedSeats.add(seatName)
                    totalHarga += hargaPerKursi
                }
                tvTotal.text = "Rp $totalHarga"
            }
        }

        // --- 2. OPER KE HALAMAN RINGKASAN (CHECKOUT) ---
        btnCheckout.setOnClickListener {
            if (totalHarga > 0) {
                val intent = Intent(this, OrderSummaryActivity::class.java)
                intent.putExtra("EXTRA_JUDUL", judulFilm)
                intent.putExtra("EXTRA_TOTAL", totalHarga)
                intent.putExtra("EXTRA_SEATS", selectedSeats.joinToString(","))
                intent.putExtra("EXTRA_JADWAL", jadwalFilm)
                // vvv BAGIAN PENTING: OPER URL GAMBAR KE RINGKASAN vvv
                intent.putExtra("EXTRA_POSTER", posterFilm)
                // ^^^ BAGIAN PENTING ^^^
                startActivity(intent)
            } else {
                Toast.makeText(this, "Pilih minimal 1 kursi", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun checkBookedSeats(judul: String) {
        RetrofitClient.instance.getBookedSeats(judul).enqueue(object : Callback<ResponseModel> {
            override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                val respon = response.body()
                if (respon != null && respon.success) {
                    val bookedList = respon.booked_seats
                    if (bookedList != null) {
                        for (seatName in bookedList) {
                            val resId = resources.getIdentifier("seat$seatName", "id", packageName)
                            if (resId != 0) {
                                val tvSeat = findViewById<TextView>(resId)
                                tvSeat.setBackgroundResource(R.drawable.seat_booked)
                                tvSeat.setTextColor(Color.parseColor("#88FFFFFF"))
                                tvSeat.tag = "BOOKED"
                            }
                        }
                    }
                }
            }
            override fun onFailure(call: Call<ResponseModel>, t: Throwable) { }
        })
    }
}
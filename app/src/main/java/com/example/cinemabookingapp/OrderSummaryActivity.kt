package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.cinemabookingapp.api.ResponseModel
import com.example.cinemabookingapp.api.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class OrderSummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order_summary)

        // 1. Inisialisasi
        // PASTIKAN ID INI SAMA DENGAN DI XML KAMU (img_poster_order)
        val imgPoster = findViewById<ImageView>(R.id.img_poster_order)

        val tvTitle = findViewById<TextView>(R.id.tv_movie_title_summary)
        val tvItemCount = findViewById<TextView>(R.id.tv_item_count)
        val tvItemPrice = findViewById<TextView>(R.id.tv_item_price)
        val tvGrandTotal = findViewById<TextView>(R.id.tv_grand_total)
        val btnPay = findViewById<Button>(R.id.btn_confirm_payment)
        val btnBack = findViewById<ImageView>(R.id.btn_back_summary)
        val rgPayment = findViewById<RadioGroup>(R.id.rg_payment_method)

        // --- 2. TERIMA SEMUA DATA FINAL ---
        val judul = intent.getStringExtra("EXTRA_JUDUL") ?: "Unknown Movie"
        val totalHargaKursi = intent.getIntExtra("EXTRA_TOTAL", 0)
        val seatsStr = intent.getStringExtra("EXTRA_SEATS") ?: ""
        val jadwal = intent.getStringExtra("EXTRA_JADWAL") ?: ""
        // vvv BAGIAN PENTING: TANGKAP URL GAMBAR DISINI vvv
        val posterUrl = intent.getStringExtra("EXTRA_POSTER")
        // ^^^ BAGIAN PENTING ^^^

        // 3. TAMPILKAN DATA
        tvTitle.text = "$judul\n$jadwal"

        // --- vvv BAGIAN PENTING: TAMPILKAN GAMBAR PAKAI GLIDE vvv ---
        if (posterUrl != null) {
            Glide.with(this)
                .load(posterUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .error(android.R.drawable.stat_notify_error)
                .into(imgPoster)
        }
        // --- ^^^ BAGIAN PENTING ^^^ ---


        // Hitung Harga
        val hargaPerTiket = 50000
        val jumlahTiket = if (hargaPerTiket > 0) totalHargaKursi / hargaPerTiket else 0
        val totalBayarFinal = totalHargaKursi + 2000

        tvItemCount.text = "Tiket ($jumlahTiket x)"
        tvItemPrice.text = "Rp $totalHargaKursi"
        tvGrandTotal.text = "Rp $totalBayarFinal"

        btnBack.setOnClickListener { finish() }

        // 4. LOGIC TOMBOL BAYAR
        btnPay.setOnClickListener {
            val selectedId = rgPayment.checkedRadioButtonId
            if (selectedId == -1) {
                Toast.makeText(this, "Pilih metode pembayaran!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val radioButton = findViewById<RadioButton>(selectedId)
            val metodeBayar = radioButton.text.toString()

            val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
            val userEmail = sharedPref.getString("email_active", "")

            if (userEmail.isNullOrEmpty()) { return@setOnClickListener }

            RetrofitClient.instance.checkout(
                userEmail, judul, totalBayarFinal, metodeBayar, seatsStr
            ).enqueue(object : Callback<ResponseModel> {
                override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                    if (response.body()?.success == true) {
                        startActivity(Intent(this@OrderSummaryActivity, SuccessActivity::class.java))
                        finish()
                    }
                }
                override fun onFailure(call: Call<ResponseModel>, t: Throwable) {}
            })
        }
    }
}
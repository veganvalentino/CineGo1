package com.example.cinemabookingapp

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemabookingapp.api.ResponseModel
import com.example.cinemabookingapp.api.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- 1. INISIALISASI KOMPONEN UI ---
        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val btnLogin = findViewById<Button>(R.id.btn_login)
        val tvRegister = findViewById<TextView>(R.id.tv_register)

        // --- 2. LOGIC TOMBOL LOGIN ---
        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            // Validasi Input Kosong
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Isi Email dan Password!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Panggil API Login ke Server
            RetrofitClient.instance.login(email, password).enqueue(object : Callback<ResponseModel> {
                override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                    val respon = response.body()

                    if (respon != null && respon.success) {
                        // === LOGIN SUKSES ===

                        // A. SIMPAN SESI LOGIN (PENTING UNTUK RIWAYAT TIKET)
                        // Kita simpan email ke memori HP agar bisa dibaca di halaman lain
                        val sharedPref: SharedPreferences = getSharedPreferences("UserSession", MODE_PRIVATE)
                        val editor = sharedPref.edit()
                        editor.putString("email_active", email)
                        editor.apply()

                        // B. TAMPILKAN KODE OTP (SIMULASI)
                        // Karena tidak kirim email beneran, kita intip kodenya lewat Toast
                        Toast.makeText(this@MainActivity, "Kode OTP Anda: ${respon.otp_simulasi}", Toast.LENGTH_LONG).show()

                        // C. PINDAH KE HALAMAN VERIFIKASI
                        val intent = Intent(this@MainActivity, VerificationActivity::class.java)

                        // Kirim email ke halaman sebelah untuk verifikasi
                        intent.putExtra("EXTRA_EMAIL", email)

                        startActivity(intent)
                        // Note: Jangan di-finish() dulu, agar user bisa back kalau salah ketik email

                    } else {
                        // Login Gagal (Password salah / User tidak ditemukan)
                        Toast.makeText(this@MainActivity, "Login Gagal: ${respon?.message}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<ResponseModel>, t: Throwable) {
                    // Error Koneksi (Server mati / Internet putus / PHP Error)
                    Toast.makeText(this@MainActivity, "Error Koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        // --- 3. LOGIC PINDAH KE REGISTER ---
        tvRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}
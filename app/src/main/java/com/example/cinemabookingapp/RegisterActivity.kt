package com.example.cinemabookingapp

import android.content.Intent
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

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Inisialisasi
        val etName = findViewById<EditText>(R.id.et_reg_name)
        val etEmail = findViewById<EditText>(R.id.et_reg_email)
        val etPass = findViewById<EditText>(R.id.et_reg_password)
        val etConfirmPass = findViewById<EditText>(R.id.et_reg_confirm_password)
        val btnRegister = findViewById<Button>(R.id.btn_register)
        val tvLoginLink = findViewById<TextView>(R.id.tv_login_link)

        // LOGIC TOMBOL DAFTAR
        btnRegister.setOnClickListener {
            val name = etName.text.toString()
            val email = etEmail.text.toString()
            val pass = etPass.text.toString()
            val confirmPass = etConfirmPass.text.toString()

            // 1. Validasi Input
            if (name.isEmpty() || email.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Mohon lengkapi semua data!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass != confirmPass) {
                Toast.makeText(this, "Password tidak sama!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. PANGGIL API REGISTER (Kirim data ke PHP)
            RetrofitClient.instance.register(name, email, pass).enqueue(object : Callback<ResponseModel> {
                override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                    val respon = response.body()

                    if (respon != null && respon.success) {
                        Toast.makeText(this@RegisterActivity, "Berhasil! Silakan Login.", Toast.LENGTH_LONG).show()

                        // Kembali ke Login
                        val intent = Intent(this@RegisterActivity, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        // Gagal (Misal email sudah ada)
                        Toast.makeText(this@RegisterActivity, "Gagal: ${respon?.message}", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onFailure(call: Call<ResponseModel>, t: Throwable) {
                    Toast.makeText(this@RegisterActivity, "Error Koneksi: ${t.message}", Toast.LENGTH_SHORT).show()
                }
            })
        }

        // Link ke Login
        tvLoginLink.setOnClickListener {
            finish() // Cukup finish() untuk menutup register dan balik ke login
        }
    }
}
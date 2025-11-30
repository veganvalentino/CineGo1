package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class SuccessActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_success)

        val btnHome = findViewById<Button>(R.id.btn_back_home)

        btnHome.setOnClickListener {
            // Pindah ke Home
            val intent = Intent(this, HomeActivity::class.java)

            // TEKNIK PENTING: Membersihkan Tumpukan Activity
            // Ini akan menutup semua halaman sebelumnya (Detail, Summary, dll)
            // Jadi user mulai bersih dari Home lagi.
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }
    }
}
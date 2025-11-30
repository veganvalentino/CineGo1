package com.example.cinemabookingapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val btnBack = findViewById<ImageView>(R.id.btn_back)
        val btnSave = findViewById<Button>(R.id.btn_save)

        btnBack.setOnClickListener { finish() } // Kembali ke menu sebelumnya

        btnSave.setOnClickListener {
            // Simulasi simpan data
            Toast.makeText(this, "Profil Berhasil Diupdate!", Toast.LENGTH_SHORT).show()
            finish() // Tutup halaman setelah simpan
        }
    }
}
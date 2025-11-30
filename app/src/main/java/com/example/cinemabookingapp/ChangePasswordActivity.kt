package com.example.cinemabookingapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ChangePasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_change_password)

        val btnBack = findViewById<ImageView>(R.id.btn_back_pass)
        val btnSave = findViewById<Button>(R.id.btn_save_pass)
        val etNew = findViewById<EditText>(R.id.et_new_pass)
        val etConfirm = findViewById<EditText>(R.id.et_confirm_pass)

        btnBack.setOnClickListener { finish() }

        btnSave.setOnClickListener {
            val pass1 = etNew.text.toString()
            val pass2 = etConfirm.text.toString()

            if (pass1 == pass2 && pass1.isNotEmpty()) {
                Toast.makeText(this, "Password Berhasil Diganti!", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                Toast.makeText(this, "Password tidak cocok!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
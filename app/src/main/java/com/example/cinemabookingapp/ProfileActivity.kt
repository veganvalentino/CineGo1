package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // --- INISIALISASI NAVIGASI UTAMA ---
        val navHome = findViewById<LinearLayout>(R.id.nav_home_profile)
        val navTicket = findViewById<LinearLayout>(R.id.nav_ticket_profile)
        val btnLogout = findViewById<Button>(R.id.btn_logout)

        // --- INISIALISASI MENU PROFIL ---
        val menuEdit = findViewById<TextView>(R.id.menu_edit_profile)
        val menuPass = findViewById<TextView>(R.id.menu_change_password)

        // Pastikan ID ini ada di activity_profile.xml
        val menuHelp = findViewById<TextView>(R.id.menu_help_center)


        // --- LOGIC PINDAH HALAMAN MENU ---

        // 1. Edit Profil
        menuEdit.setOnClickListener {
            val intent = Intent(this, EditProfileActivity::class.java)
            startActivity(intent)
        }

        // 2. Ubah Password
        menuPass.setOnClickListener {
            val intent = Intent(this, ChangePasswordActivity::class.java)
            startActivity(intent)
        }

        // 3. Pusat Bantuan (PERBAIKAN DISINI)
        // JANGAN arahkan ke HomeActivity, tapi ke HelpCenterActivity
        menuHelp.setOnClickListener {
            val intent = Intent(this, HelpCenterActivity::class.java)
            startActivity(intent)
        }


        // --- LOGIC NAVIGASI BAWAH ---

        // Pindah ke Home
        navHome.setOnClickListener {
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        // Pindah ke Tiket
        navTicket.setOnClickListener {
            val intent = Intent(this, TicketActivity::class.java)
            startActivity(intent)
            overridePendingTransition(0, 0)
            finish()
        }

        // --- LOGIC LOGOUT ---
        btnLogout.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
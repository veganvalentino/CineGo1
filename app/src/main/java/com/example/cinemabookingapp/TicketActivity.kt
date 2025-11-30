package com.example.cinemabookingapp

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemabookingapp.api.ResponseModel
import com.example.cinemabookingapp.api.RetrofitClient
import com.example.cinemabookingapp.api.TransactionModel
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TicketActivity : AppCompatActivity() {

    private lateinit var rvTicket: RecyclerView
    private lateinit var adapter: TicketAdapter
    private var listTicket = ArrayList<TransactionModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ticket)

        val navHome = findViewById<LinearLayout>(R.id.nav_home)
        rvTicket = findViewById(R.id.rv_ticket_history)

        // 1. Ambil Email dari Sesi Login
        val sharedPref = getSharedPreferences("UserSession", MODE_PRIVATE)
        val emailActive = sharedPref.getString("email_active", null)

        // 2. Setup RecyclerView
        rvTicket.layoutManager = LinearLayoutManager(this)
        adapter = TicketAdapter(listTicket)
        rvTicket.adapter = adapter

        // 3. Panggil Data dari Server
        if (emailActive != null) {
            getDataTicket(emailActive)
        } else {
            Toast.makeText(this, "Silakan Login ulang", Toast.LENGTH_SHORT).show()
        }

        // Navigasi
        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
            overridePendingTransition(0, 0)
            finish()
        }
    }

    private fun getDataTicket(email: String) {
        RetrofitClient.instance.getTickets(email).enqueue(object : Callback<ResponseModel> {
            override fun onResponse(call: Call<ResponseModel>, response: Response<ResponseModel>) {
                val respon = response.body()
                if (respon != null && respon.success) {
                    // Masukkan data dari server ke List
                    listTicket.clear()

                    // Cegah null pointer jika history kosong
                    respon.history?.let {
                        listTicket.addAll(it)
                    }

                    adapter.notifyDataSetChanged()
                }
            }

            override fun onFailure(call: Call<ResponseModel>, t: Throwable) {
                Toast.makeText(this@TicketActivity, "Gagal memuat tiket", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
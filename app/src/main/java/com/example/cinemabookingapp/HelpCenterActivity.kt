package com.example.cinemabookingapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.EditText
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Locale

class HelpCenterActivity : AppCompatActivity() {

    private lateinit var chatList: ArrayList<ChatMessage>
    private lateinit var adapter: ChatAdapter
    private lateinit var rvChat: RecyclerView
    private lateinit var etInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_help_center)

        val btnBack = findViewById<ImageView>(R.id.btn_back_help)
        val btnSend = findViewById<ImageView>(R.id.btn_send_chat)
        rvChat = findViewById(R.id.rv_chat)
        etInput = findViewById(R.id.et_chat_input)

        chatList = ArrayList()
        adapter = ChatAdapter(chatList)
        rvChat.layoutManager = LinearLayoutManager(this)
        rvChat.adapter = adapter

        // Pesan Awal
        addBotMessage("Halo! 👋 Saya CS Bioskop Pintar.\nSilakan tanya tentang Tiket, Pembayaran, atau Film.")

        btnBack.setOnClickListener { finish() }

        btnSend.setOnClickListener {
            val text = etInput.text.toString().trim()
            if (text.isNotEmpty()) {
                // 1. Tampilkan pesan user
                addUserMessage(text)
                etInput.text.clear()

                // 2. Simulasi Bot "Sedang Mengetik..." (Delay 1 detik)
                showTypingEffect(text)
            }
        }
    }

    private fun addUserMessage(message: String) {
        chatList.add(ChatMessage(message, true))
        adapter.notifyItemInserted(chatList.size - 1)
        rvChat.scrollToPosition(chatList.size - 1)
    }

    private fun addBotMessage(message: String) {
        chatList.add(ChatMessage(message, false))
        adapter.notifyItemInserted(chatList.size - 1)
        rvChat.scrollToPosition(chatList.size - 1)
    }

    private fun showTypingEffect(userMessage: String) {
        // Delay 1000ms (1 detik) biar terasa seperti chat beneran
        Handler(Looper.getMainLooper()).postDelayed({
            val reply = generateSmartReply(userMessage)
            addBotMessage(reply)
        }, 1000)
    }

    // --- OTAK CHATBOT LOKAL (LOGIKA PINTAR) ---
    private fun generateSmartReply(input: String): String {
        val msg = input.lowercase(Locale.getDefault())

        // 1. SAPAAN
        if (msg.contains("halo") || msg.contains("hi") || msg.contains("pagi") || msg.contains("malam")) {
            return "Halo juga Kak! Ada yang bisa saya bantu hari ini? 🍿"
        }

        // 2. PEMBAYARAN
        if (msg.contains("bayar") || msg.contains("dana") || msg.contains("gopay") || msg.contains("ovo")) {
            return "Untuk pembayaran, kami menerima DANA, GoPay, dan OVO. \n\nPastikan saldo mencukupi sebelum checkout ya!"
        }

        // 3. TIKET & HARGA
        if (msg.contains("harga") || msg.contains("biaya")) {
            return "Harga tiket rata-rata Rp 50.000 (belum termasuk biaya admin Rp 2.000). Murah kan? 😉"
        }
        if (msg.contains("beli") || msg.contains("pesan")) {
            return "Caranya gampang:\n1. Pilih Film di Home\n2. Klik 'Beli Tiket'\n3. Pilih Kursi & Bayar."
        }

        // 4. REFUND / BATAL
        if (msg.contains("refund") || msg.contains("batal") || msg.contains("cancel")) {
            return "Mohon maaf Kak 🙏, tiket yang sudah dibeli tidak dapat dibatalkan atau di-refund sesuai kebijakan bioskop."
        }

        // 5. REKOMENDASI FILM
        if (msg.contains("film") || msg.contains("rekomendasi") || msg.contains("nonton")) {
            return "Film yang lagi HYPE banget sekarang 'Attack on Titan' dan 'Avengers'. Cek menu 'Sedang Tayang' di Home ya!"
        }

        // 6. LOKASI
        if (msg.contains("lokasi") || msg.contains("dimana") || msg.contains("tempat")) {
            return "Saat ini kami baru tersedia di Cinema XXI Semarang. Cabang lain segera menyusul! 🏙️"
        }

        // 7. TERIMA KASIH
        if (msg.contains("makasih") || msg.contains("thanks")) {
            return "Sama-sama! Selamat menonton ya! 🎬"
        }

        // 8. JAWABAN DEFAULT (Kalo bingung)
        return "Maaf, saya kurang paham maksudnya. 🤔\n\nBisa tanya seputar: 'Cara Bayar', 'Harga Tiket', atau 'Lokasi'?"
    }
}
package com.example.cinemabookingapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ChatAdapter(private val chatList: ArrayList<ChatMessage>) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    // Kode tipe untuk membedakan pesan
    private val TYPE_USER = 1
    private val TYPE_BOT = 2

    // Menentukan layout mana yang dipakai (Kiri atau Kanan)
    override fun getItemViewType(position: Int): Int {
        return if (chatList[position].isUser) TYPE_USER else TYPE_BOT
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return if (viewType == TYPE_USER) {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_right, parent, false)
            UserViewHolder(view)
        } else {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.item_chat_left, parent, false)
            BotViewHolder(view)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val chat = chatList[position]
        if (getItemViewType(position) == TYPE_USER) {
            (holder as UserViewHolder).tvMsg.text = chat.message
        } else {
            (holder as BotViewHolder).tvMsg.text = chat.message
        }
    }

    override fun getItemCount(): Int = chatList.size

    // Kelas Penampung (ViewHolder)
    class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMsg: TextView = itemView.findViewById(R.id.tv_msg_user)
    }

    class BotViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvMsg: TextView = itemView.findViewById(R.id.tv_msg_bot)
    }
}
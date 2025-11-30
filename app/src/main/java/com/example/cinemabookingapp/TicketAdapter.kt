package com.example.cinemabookingapp

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemabookingapp.api.TransactionModel

class TicketAdapter(private val list: ArrayList<TransactionModel>) : RecyclerView.Adapter<TicketAdapter.Holder>() {

    class Holder(view: View) : RecyclerView.ViewHolder(view) {
        val tvTitle = view.findViewById<TextView>(R.id.tv_history_title)
        val tvDate = view.findViewById<TextView>(R.id.tv_history_date)
        val tvMethod = view.findViewById<TextView>(R.id.tv_history_method)
        val tvPrice = view.findViewById<TextView>(R.id.tv_history_price)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_ticket_history, parent, false)
        return Holder(view)
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val data = list[position]
        holder.tvTitle.text = data.movie_title
        holder.tvDate.text = data.created_at
        holder.tvMethod.text = data.payment_method
        holder.tvPrice.text = "Rp ${data.total_price}"

        // Jika diklik -> Buka QR Code
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, SuccessActivity::class.java)
            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = list.size
}
package com.example.eventapp.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.eventapp.databinding.ItemEventBinding
import com.example.eventapp.model.Event

class EventAdapter(
    private val list: List<Event>,
    private val onDelete: (Event) -> Unit      // callback delete

) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemEventBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemEventBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }


    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = list[position]

        holder.binding.tvTitle.text = event.title
        holder.binding.tvLocation.text = event.location
        holder.binding.tvStatus.text = event.status
        holder.binding.btnDelete.setOnClickListener {
            onDelete(event)   // <--- WAJIB ADA
        }


        when (event.status.lowercase()) {
            "completed" -> holder.binding.tvStatus.setTextColor(Color.GREEN)
            "cancelled" -> holder.binding.tvStatus.setTextColor(Color.RED)
            "ongoing" -> holder.binding.tvStatus.setTextColor(Color.BLUE)
            "upcoming" -> holder.binding.tvStatus.setTextColor(Color.MAGENTA)
        }


        // Detail
        holder.binding.btnDetail.setOnClickListener {
            val context = holder.itemView.context


            val detailText = """
        ID: ${event.id}
        Judul: ${event.title}
        Tanggal: ${event.date}
        Waktu: ${event.time}
        Lokasi: ${event.location}
        Deskripsi: ${event.description}
        Kapasitas: ${event.capacity}
        Status: ${event.status}
    """.trimIndent()

            androidx.appcompat.app.AlertDialog.Builder(context)
                .setTitle("Detail Event")
                .setMessage(detailText)
                .setPositiveButton("OK", null)
                .show()
        }



        // Long click = delete
        holder.itemView.setOnLongClickListener {
            onDelete(event)
            true
        }
    }

    override fun getItemCount(): Int = list.size
}

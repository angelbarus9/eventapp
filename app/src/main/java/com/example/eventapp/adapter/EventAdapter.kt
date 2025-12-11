package com.example.eventapp.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.eventapp.databinding.ItemEventBinding
import com.example.eventapp.model.Event

class EventAdapter(
    private val events: List<Event>,
    private val onItemClick: (Event) -> Unit,
    private val onDeleteClick: (Event) -> Unit
) : RecyclerView.Adapter<EventAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemEventBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val e = events[position]
        holder.binding.tvName.text = e.title
        holder.binding.tvDate.text = "${e.date}  ${e.time}"

        holder.binding.root.setOnClickListener { onItemClick(e) }
        holder.binding.btnDelete.setOnClickListener { onDeleteClick(e) }
    }

    override fun getItemCount() = events.size
}

package com.example.eventapp.ui.main

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eventapp.adapter.EventAdapter
import com.example.eventapp.api.ApiClient
import com.example.eventapp.databinding.ActivityMainBinding
import com.example.eventapp.model.Event
import com.example.eventapp.model.EventResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: EventAdapter
    private var list = mutableListOf<Event>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecycler()
        loadData()

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddEditActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        loadData()
    }

    private fun setupRecycler() {
        adapter = EventAdapter(
            list,
            onItemClick = { event ->
                val intent = Intent(this, AddEditActivity::class.java)
                intent.putExtra("ID", event.id)
                intent.putExtra("TITLE", event.title)
                intent.putExtra("DATE", event.date)
                intent.putExtra("TIME", event.time)
                intent.putExtra("LOCATION", event.location)
                intent.putExtra("DESCRIPTION", event.description)
                intent.putExtra("CAPACITY", event.capacity)
                intent.putExtra("STATUS", event.status)
                startActivity(intent)
            },
            onDeleteClick = { event ->
                deleteEvent(event.id)
            }
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun loadData() {
        ApiClient.api.getEvents().enqueue(object : Callback<EventResponse> {
            override fun onResponse(call: Call<EventResponse>, res: Response<EventResponse>) {
                if (res.isSuccessful) {
                    val body = res.body()
                    if (body != null) {
                        list.clear()
                        list.addAll(body.data)   // AMBIL DARI JSON -> data:[]
                        adapter.notifyDataSetChanged()
                    }
                }
            }

            override fun onFailure(call: Call<EventResponse>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Gagal memuat data", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun deleteEvent(id: Int) {
        ApiClient.api.deleteEvent(id).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                Toast.makeText(this@MainActivity, "Berhasil dihapus", Toast.LENGTH_SHORT).show()
                loadData()
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

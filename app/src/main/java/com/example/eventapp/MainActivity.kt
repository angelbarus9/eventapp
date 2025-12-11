package com.example.eventapp

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eventapp.adapter.EventAdapter
import com.example.eventapp.api.ApiClient
import com.example.eventapp.databinding.ActivityMainBinding
import com.example.eventapp.model.Event
import com.example.eventapp.ui.theme.detail.AddEditActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var eventAdapter: EventAdapter
    private var eventList = mutableListOf<Event>()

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
        eventAdapter = EventAdapter(
            events = eventList,
            onClick = { event ->
                val intent = Intent(this, AddEditActivity::class.java)
                intent.putExtra("EVENT_ID", event.id)
                intent.putExtra("EVENT_NAME", event.name)
                intent.putExtra("EVENT_DATE", event.date)
                intent.putExtra("EVENT_TIME", event.time)
                startActivity(intent)
            }
        )

        binding.recyclerView.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = eventAdapter
        }
    }

    private fun loadData() {
        ApiClient.api.getEvents().enqueue(object : Callback<List<Event>> {
            override fun onResponse(call: Call<List<Event>>, response: Response<List<Event>>) {
                if (response.isSuccessful) {
                    eventList.clear()
                    eventList.addAll(response.body() ?: emptyList())
                    eventAdapter.notifyDataSetChanged()
                }
            }

            override fun onFailure(call: Call<List<Event>>, t: Throwable) {
                Toast.makeText(this@MainActivity, "Gagal mengambil data", Toast.LENGTH_SHORT).show()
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
                Toast.makeText(this@MainActivity, "Gagal menghapus", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

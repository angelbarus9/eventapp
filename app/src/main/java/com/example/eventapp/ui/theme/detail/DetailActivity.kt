package com.example.eventapp.ui.theme.detail

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.eventapp.api.ApiService
import com.example.eventapp.databinding.ActivityDetailBinding
import com.example.eventapp.model.Event
import com.example.eventapp.api.ApiClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailActivity : AppCompatActivity() {

    private lateinit var bind: ActivityDetailBinding
    private val api by lazy { ApiClient.instance.create(ApiService::class.java) }
    private var eventId = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bind = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(bind.root)

        eventId = intent.getIntExtra("id", 0)

        loadData()

        bind.btnUpdate.setOnClickListener { updateEvent() }
        bind.btnDelete.setOnClickListener { deleteEvent() }
    }

    private fun loadData() {
        api.getEventById(eventId).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, r: Response<Event>) {
                val e = r.body()!!
                bind.inputNama.setText(e.nama)
                bind.inputTanggal.setText(e.tanggal)
                bind.inputWaktu.setText(e.waktu)
                bind.inputLokasi.setText(e.lokasi)
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {}
        })
    }

    private fun updateEvent() {
        val e = Event(
            nama = bind.inputNama.text.toString(),
            tanggal = bind.inputTanggal.text.toString(),
            waktu = bind.inputWaktu.text.toString(),
            lokasi = bind.inputLokasi.text.toString()
        )

        api.updateEvent(eventId, e).enqueue(object : Callback<Map<String, Any>> {
            override fun onResponse(call: Call<Map<String, Any>>, response: Response<Map<String, Any>>) {
                finish()
            }

            override fun onFailure(call: Call<Map<String, Any>>, t: Throwable) {}
        })
    }

    private fun deleteEvent() {
        api.deleteEvent(eventId).enqueue(object : Callback<Map<String, Any>> {
            override fun onResponse(call: Call<Map<String, Any>>, response: Response<Map<String, Any>>) {
                finish()
            }

            override fun onFailure(call: Call<Map<String, Any>>, t: Throwable) {}
        })
    }
}

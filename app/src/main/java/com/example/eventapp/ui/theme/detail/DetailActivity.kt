package com.example.eventapp.ui.theme.detail

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.eventapp.api.ApiClient
import com.example.eventapp.databinding.ActivityDetailBinding
import com.example.eventapp.model.Event
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DetailActivity : AppCompatActivity() {

    private lateinit var bind: ActivityDetailBinding
    private val api by lazy { ApiClient.api }

    private var eventId = 0
    private var currentEvent: Event? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        bind = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(bind.root)

        eventId = intent.getIntExtra("ID", 0)

        loadData()

        bind.btnUpdate.setOnClickListener { updateEvent() }
        bind.btnDelete.setOnClickListener { deleteEvent() }
    }

    private fun loadData() {
        api.getEventById(eventId).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, response: Response<Event>) {
                if (response.isSuccessful) {
                    val e = response.body()
                    if (e != null) {
                        currentEvent = e
                        bind.inputNama.setText(e.title)
                        bind.inputTanggal.setText(e.date)
                        bind.inputWaktu.setText(e.time)
                        bind.inputLokasi.setText(e.location)
                        bind.inputDeskripsi.setText(e.description ?: "")
                        bind.inputCapacity.setText(e.capacity?.toString() ?: "")
                        bind.inputStatus.setText(e.status)
                    }
                } else {
                    Toast.makeText(this@DetailActivity, "Gagal memuat data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@DetailActivity, "Koneksi gagal", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun updateEvent() {
        val e = Event(
            id = eventId,
            title = bind.inputNama.text.toString(),
            date = bind.inputTanggal.text.toString(),
            time = bind.inputWaktu.text.toString(),
            location = bind.inputLokasi.text.toString(),
            description = bind.inputDeskripsi.text.toString(),
            capacity = bind.inputCapacity.text.toString().toIntOrNull(),
            status = bind.inputStatus.text.toString(),
            created_at = currentEvent?.created_at ?: "",
            updated_at = "" // backend biasanya generate otomatis
        )

        api.updateEvent(eventId, e).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, response: Response<Event>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@DetailActivity, "Data berhasil diperbarui", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@DetailActivity, "Gagal memperbarui data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@DetailActivity, "Koneksi gagal", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun deleteEvent() {
        api.deleteEvent(eventId).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@DetailActivity, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                    finish()
                } else {
                    Toast.makeText(this@DetailActivity, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(this@DetailActivity, "Koneksi gagal", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

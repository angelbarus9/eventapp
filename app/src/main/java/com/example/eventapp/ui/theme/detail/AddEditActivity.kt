package com.example.eventapp.ui.theme.detail

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.example.eventapp.api.ApiClient
import com.example.eventapp.databinding.ActivityAddEditBinding
import com.example.eventapp.model.Event
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AddEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBinding
    private var isEdit = false
    private var eventId = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // cek apakah edit
        eventId = intent.getIntExtra("EVENT_ID", -1)
        if (eventId != -1) {
            isEdit = true
            binding.edtTitle.setText(intent.getStringExtra("EVENT_TITLE"))
            binding.edtDescription.setText(intent.getStringExtra("EVENT_DESC"))
            binding.btnSave.text = "Update Event"
        }

        binding.btnSave.setOnClickListener {
            if (isEdit) {
                updateEvent()
            } else {
                createEvent()
            }
        }
    }

    private fun createEvent() {
        val event = Event(
            id = 0,
            title = binding.edtTitle.text.toString(),
            description = binding.edtDescription.text.toString()
        )

        ApiClient.api.createEvent(event).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, response: Response<Event>) {
                Toast.makeText(this@AddEditActivity, "Event berhasil dibuat", Toast.LENGTH_SHORT).show()
                finish()
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@AddEditActivity, "Gagal membuat event", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun updateEvent() {
        val event = Event(
            id = eventId,
            title = binding.edtTitle.text.toString(),
            description = binding.edtDescription.text.toString()
        )

        ApiClient.api.updateEvent(eventId, event).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, response: Response<Event>) {
                Toast.makeText(this@AddEditActivity, "Event diperbarui", Toast.LENGTH_SHORT).show()
                finish()
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@AddEditActivity, "Gagal update event", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

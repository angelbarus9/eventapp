package com.example.eventapp.ui.main

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.eventapp.api.ApiClient
import com.example.eventapp.databinding.ActivityAddEditBinding
import com.example.eventapp.model.Event
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AddEditActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddEditBinding
    private var eventId: Int? = null
    private var isEdit = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        eventId = intent.getIntExtra("ID", -1)
        isEdit = eventId != -1

        if (isEdit) {
            binding.etName.setText(intent.getStringExtra("TITLE") ?: "")
            binding.etDate.setText(intent.getStringExtra("DATE") ?: "")
            binding.etTime.setText(intent.getStringExtra("TIME") ?: "")
            binding.etLocation.setText(intent.getStringExtra("LOCATION") ?: "")
            binding.etDescription.setText(intent.getStringExtra("DESCRIPTION") ?: "")
            binding.etCapacity.setText(intent.getStringExtra("CAPACITY") ?: "")
        }

        binding.btnSave.setOnClickListener {
            if (isEdit) updateEvent()
            else addEvent()
        }
    }

    private fun addEvent() {
        val event = Event(
            id = 0,
            title = binding.etName.text.toString(),
            date = binding.etDate.text.toString(),
            time = binding.etTime.text.toString(),
            location = binding.etLocation.text.toString(),
            description = binding.etDescription.text.toString(),
            capacity = binding.etCapacity.text.toString().toIntOrNull(),
            status = "upcoming",
            created_at = "",
            updated_at = ""
        )

        ApiClient.api.addEvent(event).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, res: Response<Event>) {
                if (res.isSuccessful) {
                    Toast.makeText(this@AddEditActivity, "Event berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@AddEditActivity, "Koneksi gagal", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun updateEvent() {
        val event = Event(
            id = eventId!!,
            title = binding.etName.text.toString(),
            date = binding.etDate.text.toString(),
            time = binding.etTime.text.toString(),
            location = binding.etLocation.text.toString(),
            description = binding.etDescription.text.toString(),
            capacity = binding.etCapacity.text.toString().toIntOrNull(),
            status = "upcoming",
            created_at = "",
            updated_at = ""
        )

        ApiClient.api.updateEvent(eventId!!, event).enqueue(object : Callback<Event> {
            override fun onResponse(call: Call<Event>, res: Response<Event>) {
                if (res.isSuccessful) {
                    Toast.makeText(this@AddEditActivity, "Event berhasil diperbarui", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }

            override fun onFailure(call: Call<Event>, t: Throwable) {
                Toast.makeText(this@AddEditActivity, "Koneksi gagal", Toast.LENGTH_SHORT).show()
            }
        })
    }
}

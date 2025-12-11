package com.example.eventapp.api

import com.example.eventapp.model.Event
import com.example.eventapp.model.EventResponse
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("events")
    fun getEvents(): Call<EventResponse>   // <-- ganti dari Call<List<Event>>

    @POST("events")
    fun addEvent(@Body event: Event): Call<Event>

    @PUT("events/{id}")
    fun updateEvent(@Path("id") id: Int, @Body event: Event): Call<Event>

    @DELETE("events/{id}")
    fun deleteEvent(@Path("id") id: Int): Call<Void>
}

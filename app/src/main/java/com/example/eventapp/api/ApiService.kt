package com.example.eventapp.api

import com.example.eventapp.model.Event
import retrofit2.Call
import retrofit2.http.*

interface ApiService {

    @GET("events")
    fun getEvents(): Call<List<Event>>

    @GET("events/{id}")
    fun getEventById(@Path("id") id: Int): Call<Event>

    @FormUrlEncoded
    @POST("events")
    fun createEvent(
        @Field("name") name: String,
        @Field("date") date: String,
        @Field("time") time: String,
        @Field("location") location: String
    ): Call<Event>

    @FormUrlEncoded
    @PUT("events/{id}")
    fun updateEvent(
        @Path("id") id: Int,
        @Field("name") name: String,
        @Field("date") date: String,
        @Field("time") time: String,
        @Field("location") location: String
    ): Call<Event>

    @DELETE("events/{id}")
    fun deleteEvent(@Path("id") id: Int): Call<Void>
}

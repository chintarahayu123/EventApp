package com.example.eventapp

import retrofit2.http.*

interface EventApiService {

    @POST("api.php")
    suspend fun createEvent(
        @Body body: Map<String, Any?>
    ): ApiResponse<Event>

    @GET("api.php")
    suspend fun getEventById(
        @Query("id") id: Int
    ): ApiResponse<Event>

    @GET("api.php")
    suspend fun getEventsByDate(
        @Query("date") date: String
    ): ApiResponse<List<Event>>
}

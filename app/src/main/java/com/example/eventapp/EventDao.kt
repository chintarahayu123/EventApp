package com.example.eventapp

import androidx.room.*

@Dao
interface EventDao {

    @Query("SELECT * FROM events WHERE date = :date ORDER BY time ASC")
    suspend fun getByDate(date: String): List<Event>

    @Query("SELECT * FROM events ORDER BY date ASC, time ASC")
    suspend fun getAll(): List<Event>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: Event): Long

    @Update
    suspend fun update(event: Event)

    @Delete
    suspend fun delete(event: Event)
}

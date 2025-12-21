package com.example.eventapp

class EventRepository(private val dao: EventDao) {

    suspend fun getByDate(date: String): List<Event> = dao.getByDate(date)

    suspend fun insert(event: Event) = dao.insert(event)

    suspend fun update(event: Event) = dao.update(event)

    suspend fun delete(event: Event) = dao.delete(event)
}

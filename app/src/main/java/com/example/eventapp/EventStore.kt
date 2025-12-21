package com.example.eventapp

object EventStore {

    private val events = mutableListOf<Event>()
    private var nextId = 1

    fun add(
        title: String,
        date: String,
        time: String,
        location: String,
        status: String
    ): Event {
        val e = Event(
            id = nextId++,
            title = title,
            date = date,
            time = time,
            location = location,
            status = status
        )
        events.add(e)
        return e
    }

    fun getByDate(date: String): List<Event> {
        return events.filter { it.date == date }
    }

    fun delete(id: Int) {
        events.removeAll { it.id == id }
    }
}

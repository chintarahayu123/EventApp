package com.example.eventapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.eventapp.databinding.ActivityMainBinding
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var b: ActivityMainBinding
    private lateinit var repo: EventRepository
    private lateinit var adapter: EventAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityMainBinding.inflate(layoutInflater)
        setContentView(b.root)

        val db = AppDatabase.get(this)
        repo = EventRepository(db.eventDao())

        adapter = EventAdapter { e -> openDetail(e) }

        b.recyclerView.layoutManager = LinearLayoutManager(this)
        b.recyclerView.adapter = adapter

        b.btnLoad.setOnClickListener { loadByDate() }

        b.fabAdd.setOnClickListener {
            openForm(null)
        }

        // awal: kosong
        adapter.submit(emptyList())
        b.txtStatus.text = "Masukkan tanggal lalu klik LOAD EVENT"
    }

    private fun loadByDate() {
        val date = b.edtDate.text?.toString()?.trim().orEmpty()
        if (date.isBlank()) {
            b.txtStatus.text = "Tanggal harus diisi (YYYY-MM-DD)"
            adapter.submit(emptyList())
            return
        }

        lifecycleScope.launch {
            val list = repo.getByDate(date)
            adapter.submit(list)
            b.txtStatus.text = if (list.isEmpty()) "Tidak ada event di tanggal itu." else "Ditemukan ${list.size} event."
        }
    }

    private fun openForm(edit: Event?) {
        val sheet = EventFormBottomSheet()
        sheet.repo = repo
        sheet.editEvent = edit
        sheet.onSaved = {
            // refresh sesuai tanggal input sekarang
            loadByDate()
        }
        sheet.show(supportFragmentManager, "EventFormBottomSheet")
    }

    private fun openDetail(e: Event) {
        val sheet = EventDetailBottomSheet()
        sheet.repo = repo
        sheet.event = e

        sheet.onEdit = { editEvent ->
            openForm(editEvent)
        }
        sheet.onDeleted = {
            loadByDate()
        }

        sheet.show(supportFragmentManager, "EventDetailBottomSheet")
    }
}

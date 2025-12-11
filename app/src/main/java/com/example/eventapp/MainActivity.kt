package com.example.eventapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    // pakai ApiClient yang sudah kamu buat
    private val api by lazy { ApiClient.apiService }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            setContentView(R.layout.activity_main)

            // ------- Ambil view dari layout -------
            val edtTitle = findViewById<EditText>(R.id.edtTitle)
            val edtDate = findViewById<EditText>(R.id.edtDate)
            val edtTime = findViewById<EditText>(R.id.edtTime)
            val edtLocation = findViewById<EditText>(R.id.edtLocation)
            val edtDescription = findViewById<EditText>(R.id.edtDescription)
            val edtCapacity = findViewById<EditText>(R.id.edtCapacity)
            val edtStatus = findViewById<EditText>(R.id.edtStatus)

            val edtId = findViewById<EditText>(R.id.edtId)
            val edtSearchDate = findViewById<EditText>(R.id.edtSearchDate)

            val btnCreate = findViewById<Button>(R.id.btnCreate)
            val btnGetById = findViewById<Button>(R.id.btnGetById)
            val btnGetByDate = findViewById<Button>(R.id.btnGetByDate)

            val txtResult = findViewById<TextView>(R.id.txtResult)

            // ============= 1. CREATE EVENT ============
            btnCreate.setOnClickListener {
                val body = mapOf(
                    "title" to edtTitle.text.toString(),
                    "date" to edtDate.text.toString(),
                    "time" to edtTime.text.toString(),
                    "location" to edtLocation.text.toString(),
                    "description" to edtDescription.text.toString(),
                    "capacity" to edtCapacity.text.toString().toIntOrNull(),
                    "status" to edtStatus.text.toString()
                )

                lifecycleScope.launch {
                    try {
                        val response = withContext(Dispatchers.IO) {
                            api.createEvent(body)
                        }
                        txtResult.text = "CREATE RESULT:\n$response"
                    } catch (e: Exception) {
                        txtResult.text = "ERROR CREATE:\n${e.message}"
                    }
                }
            }

            // ============= 2. GET EVENT BY ID ============
            btnGetById.setOnClickListener {
                val id = edtId.text.toString().toIntOrNull()
                if (id == null) {
                    Toast.makeText(this, "Masukkan ID yang benar", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                lifecycleScope.launch {
                    try {
                        val response = withContext(Dispatchers.IO) {
                            api.getEventById(id)
                        }
                        txtResult.text = "GET BY ID RESULT:\n$response"
                    } catch (e: Exception) {
                        txtResult.text = "ERROR GET BY ID:\n${e.message}"
                    }
                }
            }

            // ============= 3. GET EVENTS BY DATE ============
            btnGetByDate.setOnClickListener {
                val date = edtSearchDate.text.toString()

                lifecycleScope.launch {
                    try {
                        // PANGGIL API DENGAN 1 PARAMETER SAJA
                        val response = withContext(Dispatchers.IO) {
                            api.getEventsByDate(date)
                        }
                        txtResult.text = "GET BY DATE RESULT:\n$response"
                    } catch (e: Exception) {
                        txtResult.text = "ERROR GET BY DATE:\n${e.message}"
                    }
                }
            }
            btnCreate.setOnClickListener {
                val title = edtTitle.text.toString()
                val date = edtDate.text.toString()
                val time = edtTime.text.toString()

                if (title.isBlank() || date.isBlank() || time.isBlank()) {
                    Toast.makeText(this, "Title, Date, Time wajib diisi", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val body = mapOf(
                    "title" to title,
                    "date" to date,
                    "time" to time,
                    "location" to edtLocation.text.toString(),
                    "description" to edtDescription.text.toString(),
                    "capacity" to edtCapacity.text.toString().toIntOrNull(),
                    "status" to edtStatus.text.toString()
                )

                lifecycleScope.launch {
                    try {
                        val response = withContext(Dispatchers.IO) {
                            api.createEvent(body)
                        }
                        txtResult.text = "CREATE RESULT:\n$response"
                    } catch (e: Exception) {
                        txtResult.text = "ERROR CREATE:\n${e.message}"
                    }
                }
            }


        } catch (e: Exception) {
            // Kalau masih ada masalah di onCreate, JANGAN crash, tampilkan toast saja
            Toast.makeText(this, "Init error: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }
}

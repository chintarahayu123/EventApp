package com.example.eventapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import androidx.lifecycle.lifecycleScope
import com.example.eventapp.databinding.DialogEventFormBinding
import kotlinx.coroutines.launch

class EventFormBottomSheet : BottomSheetDialogFragment() {

    private var _b: DialogEventFormBinding? = null
    private val b get() = _b!!

    var repo: EventRepository? = null
    var editEvent: Event? = null
    var onSaved: (() -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _b = DialogEventFormBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val e = editEvent
        b.tvHeader.text = if (e == null) "Tambah Event" else "Edit Event"

        if (e != null) {
            b.etTitle.setText(e.title)
            b.etDate.setText(e.date)
            b.etTime.setText(e.time)
            b.etLocation.setText(e.location)
            b.etStatus.setText(e.status)
        }

        b.btnSave.setOnClickListener {
            b.tvError.text = ""

            val title = b.etTitle.text?.toString()?.trim().orEmpty()
            val date = b.etDate.text?.toString()?.trim().orEmpty()
            val time = b.etTime.text?.toString()?.trim().orEmpty()
            val location = b.etLocation.text?.toString()?.trim().orEmpty()
            val status = b.etStatus.text?.toString()?.trim().orEmpty()

            val err = validate(title, date, time, location, status)
            if (err != null) {
                b.tvError.text = err
                return@setOnClickListener
            }

            val repoLocal = repo ?: return@setOnClickListener

            viewLifecycleOwner.lifecycleScope.launch {
                if (e == null) {
                    repoLocal.insert(
                        Event(
                            title = title,
                            date = date,
                            time = time,
                            location = location,
                            status = status
                        )
                    )
                } else {
                    repoLocal.update(
                        e.copy(
                            title = title,
                            date = date,
                            time = time,
                            location = location,
                            status = status
                        )
                    )
                }
                onSaved?.invoke()
                dismiss()
            }
        }
    }

    private fun validate(
        title: String, date: String, time: String, location: String, status: String
    ): String? {
        if (title.isBlank() || date.isBlank() || time.isBlank() || location.isBlank() || status.isBlank()) {
            return "Semua field harus diisi."
        }
        // date format sederhana: YYYY-MM-DD
        if (!Regex("^\\d{4}-\\d{2}-\\d{2}$").matches(date)) {
            return "Format tanggal harus YYYY-MM-DD (contoh: 2025-12-31)."
        }
        // time format sederhana: HH:MM
        if (!Regex("^\\d{2}:\\d{2}$").matches(time)) {
            return "Format jam harus HH:MM (contoh: 09:30)."
        }
        return null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}

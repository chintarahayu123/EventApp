package com.example.eventapp

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import androidx.lifecycle.lifecycleScope
import com.example.eventapp.databinding.DialogEventDetailBinding
import kotlinx.coroutines.launch

class EventDetailBottomSheet : BottomSheetDialogFragment() {

    private var _b: DialogEventDetailBinding? = null
    private val b get() = _b!!

    var repo: EventRepository? = null
    var event: Event? = null

    var onEdit: ((Event) -> Unit)? = null
    var onDeleted: (() -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _b = DialogEventDetailBinding.inflate(inflater, container, false)
        return b.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val e = event ?: return

        b.tvTitle.text = e.title
        b.tvDate.text = "Tanggal: ${e.date}"
        b.tvTime.text = "Jam: ${e.time}"
        b.tvLocation.text = "Lokasi: ${e.location}"
        b.tvStatus.text = "Status: ${e.status}"

        b.btnEdit.setOnClickListener {
            onEdit?.invoke(e)
            dismiss()
        }

        b.btnDelete.setOnClickListener {
            val repoLocal = repo ?: return@setOnClickListener
            viewLifecycleOwner.lifecycleScope.launch {
                repoLocal.delete(e)
                onDeleted?.invoke()
                dismiss()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _b = null
    }
}

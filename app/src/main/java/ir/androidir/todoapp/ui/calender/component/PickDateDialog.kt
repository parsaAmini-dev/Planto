package ir.androidir.todoapp.ui.calender.component

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.LiveData
import ir.androidir.todoapp.databinding.DialogPickDateBinding
import ir.androidir.todoapp.ui.event.dialogEvents.PickDateEvent
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class PickDateDialog(private val event: PickDateEvent, context: Context) : AlertDialog(context) {
    private val binding = DialogPickDateBinding.inflate(layoutInflater)
    private lateinit var _calendar: CalendarView
    private lateinit var selectedDate: LiveData<SimpleDate>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)


        initCalendar()
        buttons()
    }

    private fun initCalendar() {
        _calendar = CalendarView(binding.calendar)
        _calendar.initCalendar()
        selectedDate = _calendar.selectedDate
    }

    private fun buttons() {
        binding.txtCancel.setOnClickListener { dismiss() }

        binding.txtOk.setOnClickListener {
            event.onClicked(selectedDate.value ?: SimpleDate())
            dismiss()
        }

        binding.txtNoDate.setOnClickListener {
            event.onClicked(SimpleDate())
            dismiss()
        }
    }

}
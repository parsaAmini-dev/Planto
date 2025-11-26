package ir.androidir.todoapp.ui.task.main

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.DialogTaskRepetitionBinding
import ir.androidir.todoapp.ui.event.dialogEvents.TaskRepetitionEvent
import ir.androidir.todoapp.ui.viewManager.RepeatingDaysManager
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.ext.debugLog

class TaskRepetitionDialog(
    context: Context,
    private val event: TaskRepetitionEvent,
    private val defValue: List<Days>
) :
    AlertDialog(context) {
    private val binding = DialogTaskRepetitionBinding.inflate(layoutInflater)
    private val daysManager = RepeatingDaysManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawableResource(R.drawable.dialog_corners)
        setContentView(binding.root)
        daysManager.setup(binding.days, defValue)

        binding.txtSet.setOnClickListener {
            event.onClicked(daysManager.activeDays)
            dismiss()
        }
        binding.txtCancelDays.setOnClickListener { dismiss() }
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        daysManager.clearActiveDays()
    }
}
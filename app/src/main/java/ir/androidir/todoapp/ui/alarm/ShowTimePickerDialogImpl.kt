package ir.androidir.todoapp.ui.alarm

import android.app.TimePickerDialog
import android.content.Context
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class ShowTimePickerDialogImpl : IShowTimePickerDialog {
    override fun showTimePickerDialog(
        min: Int,
        hour: Int,
        context: Context,
        onPick: SimpleDate.() -> Unit
    ) = TimePickerDialog(
        context,
        { _, hourOfDay, minute -> onPick(SimpleDate(min = minute, hour = hourOfDay)) },
        hour,
        min,
        true
    ).show()
}
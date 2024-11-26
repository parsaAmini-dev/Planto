package ir.androidir.todoapp.ui.alarm

import android.content.Context
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

interface IShowTimePickerDialog {
    fun showTimePickerDialog(
        min: Int,
        hour: Int,
        context: Context,
        onPick: SimpleDate.() -> Unit
    )
}
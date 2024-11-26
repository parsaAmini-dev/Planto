package ir.androidir.todoapp.di.dialogService

import android.content.Context
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

interface IDialogService {
    fun showDeleteDialog(context: Context,onDelete : () -> Unit)
    fun showPickCategoryDialog(context: Context,event: PickCategoryEvent)
    fun showTimePicker(
        min: Int = 0,
        hour: Int = 0,
        context: Context,
        onPick: SimpleDate.() -> Unit
    )
}
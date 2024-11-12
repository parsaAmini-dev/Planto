package ir.androidir.todoapp.di.dialogService

import android.content.Context
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent

interface IDialogService {
    fun showDeleteDialog(context: Context,onDelete : () -> Unit)
    fun showPickCategoryDialog(context: Context,event: PickCategoryEvent)
}
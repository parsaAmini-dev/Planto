package ir.androidir.todoapp.di.dialogService

import android.content.Context
import ir.androidir.todoapp.ui.event.PickCategoryEvent

interface IDialogService {
    fun showDeleteDialog(context: Context,onDelete : () -> Unit)
    fun showPickCategoryDialog(context: Context,event: PickCategoryEvent)
}
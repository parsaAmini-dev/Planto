package ir.androidir.todoapp.di.dialogService

import android.content.Context
import androidx.appcompat.app.AlertDialog
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.category.DialogPickCategory
import ir.androidir.todoapp.ui.alarm.IShowTimePickerDialog
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.utils.ext.buildSimpleDialog
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class DialogServiceImpl(
    private val categoryViewModel: CategoryViewModel,
    private val timePicker: IShowTimePickerDialog
) : IDialogService {
    override fun showDeleteDialog(context: Context, onDelete: () -> Unit) =
        AlertDialog.Builder(context).buildSimpleDialog(context) { onDelete() }

    override fun showPickCategoryDialog(context: Context, event: PickCategoryEvent) =
        DialogPickCategory(categoryViewModel,event,context).show()

    override fun showTimePicker(min: Int, hour: Int, context: Context, onPick: SimpleDate.() -> Unit) =
        timePicker.showTimePickerDialog(min, hour, context, onPick)
}
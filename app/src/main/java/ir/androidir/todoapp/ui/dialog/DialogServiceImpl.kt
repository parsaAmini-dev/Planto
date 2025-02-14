package ir.androidir.todoapp.ui.dialog

import android.content.Context
import ir.androidir.todoapp.ui.alarm.IShowTimePickerDialog
import ir.androidir.todoapp.ui.calender.component.PickDateDialog
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.category.dialog.CategoryOnClickDialog
import ir.androidir.todoapp.ui.category.dialog.PickCategoryDialog
import ir.androidir.todoapp.ui.dialog.ui.buildChinesePhoneDialog
import ir.androidir.todoapp.ui.dialog.ui.buildSimpleDialog
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.event.dialogEvents.CategoryOnClickEvent
import ir.androidir.todoapp.ui.event.dialogEvents.PickDateEvent
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class DialogServiceImpl(
    private val categoryViewModel: CategoryViewModel,
    private val timePicker: IShowTimePickerDialog
) : IDialogService {
    override fun showDeleteDialog(context: Context, txt: String, onDelete: () -> Unit) =
        buildSimpleDialog(context,txt) { onDelete() }

    override fun showPickCategoryDialog(context: Context, event: PickCategoryEvent) =
        PickCategoryDialog(categoryViewModel, event, context).show()

    override fun showTimePicker(min: Int, hour: Int, context: Context, onPick: SimpleDate.() -> Unit) =
        timePicker.showTimePickerDialog(min, hour, context, onPick)

    override fun showChineseManufacturerDialog(context: Context, event: () -> Unit) =
        buildChinesePhoneDialog(context) { event() }

    override fun showCategoryOnClickDialog(context: Context, event: CategoryOnClickEvent) =
        CategoryOnClickDialog(event, context).show()

    override fun showDatePicker(context: Context, event: PickDateEvent) =
        PickDateDialog(event, context).show()
}
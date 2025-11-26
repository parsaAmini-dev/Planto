package ir.androidir.todoapp.ui.dialog

import android.content.Context
import ir.androidir.todoapp.domain.enums.Language
import ir.androidir.todoapp.domain.enums.Themes
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.event.dialogEvents.CategoryOnClickEvent
import ir.androidir.todoapp.ui.event.dialogEvents.PickDateEvent
import ir.androidir.todoapp.ui.event.dialogEvents.TaskRepetitionEvent
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

interface IDialogService {
    fun showDeleteDialog(context: Context, txt: String, onDelete: () -> Unit)
    fun showPickCategoryDialog(context: Context, event: PickCategoryEvent)
    fun showTimePicker(
        min: Int = 0,
        hour: Int = 0,
        context: Context,
        onPick: SimpleDate.() -> Unit
    )

    fun showChineseManufacturerDialog(context: Context, event: () -> Unit)
    fun showCategoryOnClickDialog(context: Context, event: CategoryOnClickEvent)
    fun showDatePicker(context: Context, event: PickDateEvent)
    fun showLanguageDialog(context: Context, event: Language.() -> Unit)
    fun showThemeDialog(context: Context, event: Themes.() -> Unit)
    fun showAboutCreatorDialog(context: Context)
    fun showAppGuideDialog(context: Context)
    fun showTaskRepetitionDialog(
        context: Context,
        event: TaskRepetitionEvent,
        defValue: List<Days> = listOf()
    )
}
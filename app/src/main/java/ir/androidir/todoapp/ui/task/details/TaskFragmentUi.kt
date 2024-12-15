package ir.androidir.todoapp.ui.task.details

import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentTaskBinding
import ir.androidir.todoapp.utils.TextFormats.alarmFormat
import ir.androidir.todoapp.utils.availableTxt
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.isNull
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setHomeButton
import ir.androidir.todoapp.utils.ext.views.setNone
import ir.androidir.todoapp.utils.simpleDate.toDateString

/**This class manage all ui changes for TaskFragment(Any ui event shouldn't be in this class) **/
class TaskFragmentUi(
    private val binding: FragmentTaskBinding,
    taskItem: TaskModel,
    private val newItem: Boolean,
    private val homeButtonAction: () -> Unit
) {
    private val _context = binding.root.context
    private var _taskItem = taskItem

    internal fun updateTaskItem(value:TaskModel) = value.also { _taskItem = it }

    internal fun setUi() = binding.apply {
        setTitleUi()
        setCategoryUi()
        setAlarmUi()
        setNoteUi()
        setDateUi()
        setToolbar()
    }

    internal fun setTitleUi() = binding.apply {
        edtTitle.setText(_taskItem.title)
    }

    internal fun setCategoryUi() = binding.apply {
        txtCategory.text = _taskItem.categoryName ?: _context.getString(R.string.category)
    }

    internal fun setAlarmUi() = binding.apply {
        txtAlarm.text =
            if (_taskItem.isAlarmNull()) _context.getString(R.string.none)
            else alarmFormat(_taskItem.alarm.second, _taskItem.alarm.first)

        alarmDisbandLayout.isGone(_taskItem.isAlarmNull())
    }

    internal fun setNoteUi() = binding.apply {
        noteDisbandLayout.isGone(_taskItem.noteId.isNull())
        txtNote.text = availableTxt(_taskItem.noteId.isNotNull(), _context)
    }

    internal fun setDateUi() = binding.apply {
        if (_taskItem.date.isDateNone()) binding.txtDate.setNone()
        else binding.txtDate.text = _taskItem.date.toDateString()

        binding.dateDisbandLayout.isGone(_taskItem.date.isDateNone())
    }

    internal fun setToolbar() =
        binding.toolBarTask.apply {
            setHomeButton { homeButtonAction() }
            title = _taskItem.title.ifBlank { _context.getString(R.string.newTask) }
            binding.deleteThisTask.isGone(newItem)      // If item is not in database it can't be deleted
        }
}

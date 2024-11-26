package ir.androidir.todoapp.ui.task.details

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentTaskBinding
import ir.androidir.todoapp.di.dialogService.IDialogService
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.TextFormats.alarmFormat
import ir.androidir.todoapp.utils.availableTxt
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.isNull
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setHomeButton
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.toDateString
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

@SuppressLint("SetTextI18n")
class TaskFragment : Fragment(), PickCategoryEvent {
    private lateinit var binding: FragmentTaskBinding
    private val viewModel: TaskViewModel by viewModel()
    private var taskItem = TaskModel()
        set(value) {
            if (value.id == 0) newItem = true   // id 0 represents new item
            field = value
        }
    private var newItem = false
    private val dialogService: IDialogService by inject()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTaskBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.observeTriggerRefresh()


        setTaskItem()
        clickEvents()
    }

    /**get the task item based on given id.if it's 0, a new item will be passed **/
    private fun setTaskItem() = lifecycleScope.launchOnIO {
        val id = TaskFragmentArgs.fromBundle(requireArguments()).itemId
        taskItem = viewModel.getTaskItem(id)
        launchOnMain { setUi() }
    }

    private fun setUi() = binding.apply {
        edtTitle.setText(taskItem.title)
        txtCategory.text = taskItem.categoryName ?: getString(R.string.category)
        txtDate.text = taskItem.date.toDateString()
        txtAlarm.text =
            if (taskItem.alarm.isNull()) getString(R.string.none) else alarmFormat(taskItem.alarm!!)
        txtNote.text = availableTxt(taskItem.noteId.isNotNull(), requireContext())
    }.also { setToolbar() }

    private fun setToolbar() = binding.toolBarTask.apply {
        setHomeButton { findNavController().popBackStack() }
        title = taskItem.title.ifBlank { getString(R.string.newTask) }
    }

    private fun clickEvents() = binding.apply {
        categoryLayout.setOnClickListener { pickCategory() }
        alarmLayout.setOnClickListener { setAlarm() }
    }

    private fun pickCategory() =
        dialogService.showPickCategoryDialog(requireContext(), this@TaskFragment)

    private fun setAlarm() {
        val time = SimpleDate.fromMillisecond(taskItem.alarm ?: 0)
        dialogService.showTimePicker(time.min, time.hour, requireContext()) {
            binding.txtAlarm.text = alarmFormat(this.min, this.hour)
            taskItem.alarm = this.toMillisecond()
        }
    }

    override fun onPickCategory(category: UiCategory) {
        taskItem.categoryName = category.name
        taskItem.categoryId = category.id
    }

    override fun onStop() {
        super.onStop()
        saveTask()
    }

    private fun saveTask() = lifecycleScope.launchOnIO {
        taskItem.title = binding.edtTitle.text.toString()
        viewModel.apply {
            if (newItem) addItem(taskItem)
            else updateItem(taskItem)
        }
    }
}

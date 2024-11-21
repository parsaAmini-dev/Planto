package ir.androidir.todoapp.ui.task.details

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentTaskBinding
import ir.androidir.todoapp.di.dialogService.IDialogService
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.availableTxt
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setHomeButton
import ir.androidir.todoapp.utils.simpleDate.toDateString
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class TaskFragment : Fragment(), PickCategoryEvent {
    private lateinit var binding: FragmentTaskBinding
    private val viewModel: TaskViewModel by viewModel()
    private var taskItem = UiTask()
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

    private fun setUi() {
        binding.edtTitle.setText(taskItem.title)
        binding.txtCategory.text = taskItem.category ?: getString(R.string.category)
        binding.txtDate.text = taskItem.date.toDateString()
        binding.txtAlarm.text = availableTxt(taskItem.alarm, requireContext())
        binding.txtNote.text = availableTxt(taskItem.note, requireContext())

        setToolbar()
    }

    private fun setToolbar() = binding.toolBarTask.apply {
        setHomeButton { findNavController().popBackStack() }
        title = taskItem.title.ifBlank { getString(R.string.newTask) }
    }

    private fun clickEvents() = binding.apply {
        categoryLayout.setOnClickListener {
            dialogService.showPickCategoryDialog(requireContext(), this@TaskFragment)
        }
    }

    override fun onPickCategory(category: UiCategory) {
        debugLog("item before : $taskItem")
        debugLog("category : $category")
        taskItem.category = category.name
        taskItem.categoryId = category.id
    }

    override fun onStop() {
        super.onStop()
        saveTask()
    }

    private fun saveTask() = lifecycleScope.launchOnIO {
        viewModel.apply {
            if (newItem) addItem(taskItem)
            else updateItem(taskItem)
        }
    }
}

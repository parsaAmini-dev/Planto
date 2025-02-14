package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentAddTaskBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.views.showKeyboard
import ir.androidir.todoapp.utils.simpleDate.now
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class AddTaskBottomSheet : BottomSheetDialogFragment(), PickCategoryEvent {
    private lateinit var binding: FragmentAddTaskBinding
    private var thisCategory = UiCategory(0)
    private val taskViewModel: TaskViewModel by activityViewModel()
    private val dialogService: IDialogService by inject()
    private var taskDate = now

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAddTaskBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.textInputLayout.editText?.showKeyboard()    // set focus on edit text as soon as bsh opened
        thisCategory =
            taskViewModel.categoryFilter ?: UiCategory(0, getString(R.string.no_category))
        binding.txtCategory.text =
            taskViewModel.categoryFilter?.name ?: getString(R.string.no_category)


        checkArguments()
        clickers()
    }

    private fun checkArguments() = AddTaskBottomSheetArgs.fromBundle(requireArguments()).data.let {
        if (it.isNotNull()) taskDate = it!!
    }

    /**set click events for views **/
    private fun clickers() {
        // Add item
        binding.fabAdd.setOnClickListener {
            addTask()
        }

        // Choose category
        binding.layoutCategory.setOnClickListener {
            dialogService.showPickCategoryDialog(requireContext(), this)
        }

        // Choose due date
        binding.imgDate.setOnClickListener {}
    }

    private fun addTask() {
        lifecycleScope.launchOnIO { taskViewModel.addItem(makeTask()) }

        taskViewModel.triggerRefresh()
        dismiss()
    }

    private fun makeTask(): TaskModel = TaskModel(
        title = binding.textInputLayout.editText?.text.toString(),
        categoryName = thisCategory.name.ifEmpty { getString(R.string.no_category) },
        categoryId = thisCategory.id,
        date = taskDate
    )

    override fun onPickCategory(category: UiCategory) = setCategory(category)

    private fun setCategory(item :UiCategory) {
        binding.txtCategory.text = item.name
        thisCategory = item
    }
}
package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.withCreated
import androidx.navigation.fragment.findNavController
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toUi
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentAddTaskBinding
import ir.androidir.todoapp.di.dialogService.IDialogService
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.showKeyboard
import ir.androidir.todoapp.utils.showSimpleSnack
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel
import kotlin.coroutines.CoroutineContext

class AddTaskBottomSheet : BottomSheetDialogFragment(), PickCategoryEvent {
    private lateinit var binding: FragmentAddTaskBinding
    private var thisCategory = UiCategory()
    private val taskViewModel: TaskViewModel by activityViewModel()
    private val dialogService: IDialogService by inject()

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


        clickers()
    }

    /**set click events for views **/
    private fun clickers() {
        // Add item
        binding.fabAdd.setOnClickListener { addTask() }

        // Choose category
        binding.layoutCategory.setOnClickListener {
            dialogService.showPickCategoryDialog(requireContext(), this)
        }

        // Choose due date
        binding.imgDate.setOnClickListener {}
    }

    private fun addTask() {
        lifecycleScope.launchOnIO {
            taskViewModel.addItem(makeTask().toUi())
        }

        taskViewModel.triggerRefresh()
        findNavController().popBackStack()
        showSimpleSnack(binding.root, getString(R.string.task_added))
    }

    private fun makeTask(): TaskModel = TaskModel(
        title = binding.textInputLayout.editText?.text.toString(),
        categoryName = thisCategory.name.ifEmpty { getString(R.string.all) },
        categoryId = thisCategory.id
    )

    override fun onPickCategory(category: UiCategory) = setCategory(category)

    private fun setCategory(item :UiCategory) {
        binding.txtCategory.text = item.name
        thisCategory = item
    }
}
package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.TaskRepetitionService
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.databinding.FragmentAddTaskBinding
import ir.androidir.todoapp.domain.model.TaskRepetition
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.event.dialogEvents.PickDateEvent
import ir.androidir.todoapp.ui.event.dialogEvents.TaskRepetitionEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.showKeyboard
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.now
import ir.androidir.todoapp.utils.simpleDate.toDateString
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class AddTaskBottomSheet : BottomSheetDialogFragment(), PickCategoryEvent, PickDateEvent {
    private lateinit var binding: FragmentAddTaskBinding
    private var thisCategory = UiCategory(0)
    private val taskViewModel: TaskViewModel by activityViewModel()
    private val dialogService: IDialogService by inject()
    private var taskDate = now
    private val taskRepetitionService: TaskRepetitionService by inject()

    /**This event and PickDateEvent both have the same parent and it's not possible to implement an
     * interface twice so instead of implementing we have to use it as an object **/
    private val taskRepetitionEvent = object : TaskRepetitionEvent {
        override fun onClicked(item: List<Days>) {
            setDate(SimpleDate(true, item))
        }
    }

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
        thisCategory =
            taskViewModel.categoryFilter ?: UiCategory(0, getString(R.string.no_category))


        checkArguments()
        setDate(taskDate)
        setUi()
        clickers()
    }

    private fun setUi() {
        // set focus on edit text as soon as bsh opened
        binding.textInputLayout.editText?.showKeyboard()

        binding.txtCategory.text =
            taskViewModel.categoryFilter?.name ?: getString(R.string.no_category)
    }

    private fun setDate(date: SimpleDate) {
        taskDate = date
        val colorDate = if (!date.isDateNone()) {
            binding.txtDate.isGone(false)
            R.color.md_theme_primary
        } else {
            binding.txtDate.isGone(true)
            R.color.md_theme_onSurface
        }

        val colorRepetition = if (date.onRepeat && date.repetitionRule.isNotEmpty()) {
            binding.txtRepeat.isGone(false)
            R.color.md_theme_primary
        } else {
            binding.txtRepeat.isGone(true)
            R.color.md_theme_onSurface
        }

        binding.imgDate.setColorFilter(
            ContextCompat.getColor(
                requireContext(),
                colorDate
            )
        )
        binding.imgRepeat.setColorFilter(
            ContextCompat.getColor(
                requireContext(),
                colorRepetition
            )
        )

        binding.txtDate.text = date.toDateString()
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
        val datePickerFun = fun() = dialogService.showDatePicker(requireContext(), this)
        binding.imgDate.setOnClickListener { datePickerFun() }
        binding.txtDate.setOnClickListener { datePickerFun() }

        // Task Repetition
        val taskRepetitionFun =
            fun() = dialogService.showTaskRepetitionDialog(
                requireContext(),
                taskRepetitionEvent,
                taskDate.repetitionRule
            )
        binding.imgRepeat.setOnClickListener { taskRepetitionFun() }
        binding.txtRepeat.setOnClickListener { taskRepetitionFun() }
    }

    private fun addTask() {
        lifecycleScope.launchOnIO {
            taskViewModel.addItem(makeTask())
            if (taskDate.onRepeat)
                taskRepetitionService.adjustTaskRepetition(
                    TaskRepetition(taskViewModel.getLastId(), taskDate.repetitionRule.sorted())
                )
        }

        taskViewModel.triggerRefresh()
        dismiss()
    }

    private fun makeTask(): TaskModel = TaskModel(
        title = binding.textInputLayout.editText?.text.toString(),
        categoryName = thisCategory.name,
        categoryId = thisCategory.id,
        date = taskDate
    )

    private fun setCategory(item: UiCategory) {
        binding.txtCategory.text = item.name.ifEmpty { getString(R.string.no_category) }
        thisCategory = item
    }

    override fun onPickCategory(category: UiCategory) = setCategory(category)

    // Date picker event
    override fun onClicked(item: SimpleDate) = setDate(item)
}
package ir.androidir.todoapp.ui.task.details

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.local.sharedPreferences.getChineseManufacturerPermission
import ir.androidir.todoapp.databinding.FragmentTaskBinding
import ir.androidir.todoapp.domain.enums.AlarmFailure
import ir.androidir.todoapp.domain.enums.AlarmFailure.AlarmBeforeDueDate
import ir.androidir.todoapp.domain.enums.AlarmFailure.DueDateUnavailable
import ir.androidir.todoapp.domain.enums.AlarmFailure.TaskInPast
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.permission.model.AppPermission
import ir.androidir.todoapp.domain.permission.model.getString
import ir.androidir.todoapp.domain.permission.service.IPermissionService
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.ui.event.dialogEvents.PickDateEvent
import ir.androidir.todoapp.ui.message.ISnackBarService
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.DelayCounter
import ir.androidir.todoapp.utils.constatns.DAY_TO_MILLISECONDS
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.isDeviceChinese
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.now
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

@SuppressLint("SetTextI18n")
open class TaskFragment : Fragment(), PickCategoryEvent, PickDateEvent {
    private lateinit var binding: FragmentTaskBinding
    private lateinit var ui: TaskFragmentUi
    private var newItem = false
    private var taskItem = TaskModel()
        set(value) {
            if (value.id == 0) newItem = true   // id 0 represents new item
            ui.updateTaskItem(value)
            field = value
        }
    private val viewModel: TaskViewModel by viewModel()
    private val dialogService: IDialogService by inject()
    private val permissionService: IPermissionService by inject()
    private val snackBarService: ISnackBarService by inject()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        BottomNavEvent.navigationEnabled(false)     //BottomNav shouldn't be visible in this fragment

        binding = FragmentTaskBinding.inflate(layoutInflater)
        ui = TaskFragmentUi(binding, taskItem, newItem) { findNavController().popBackStack() }
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.observeEvents()


        setTaskItem()
        clickEvents()
    }

    /**get the task item based on given id.if it's 0, a new item will be passed **/
    private fun setTaskItem() = lifecycleScope.launchOnIO {
        val id = TaskFragmentArgs.fromBundle(requireArguments()).itemId
        taskItem = viewModel.getTaskItem(id)
        launchOnMain { ui.setUi() }
    }

    private fun clickEvents() = binding.apply {
        deleteThisTask.setOnClickListener {
            dialogService.showDeleteDialog(requireContext(),getString(R.string.delete_task)) {
                deleteTask()
                findNavController().popBackStack()
            }
        }
        categoryLayout.setOnClickListener { pickCategory() }
        alarmLayout.setOnClickListener { setAlarm() }
        dateLayout.setOnClickListener {
            dialogService.showDatePicker(requireContext(), this@TaskFragment)
        }


        alarmDisbandLayout.setOnClickListener {
            taskItem.alarm =
                Pair(-1, -1)       // negative number for all fields means "without alarm"
            ui.setAlarmUi()
        }
        dateDisbandLayout.setOnClickListener {
            taskItem.date = SimpleDate()    // zero for all fields means "without date"
            ui.setDateUi()
        }
//        noteDisbandLayout.setOnClickListener {
//            taskItem.noteId = -1
//            ui.setNoteUi()
//        }
    }

    private fun deleteTask() = lifecycleScope.launchOnIO { viewModel.deleteItem(taskItem.id ?: -1) }

    private fun pickCategory() =
        dialogService.showPickCategoryDialog(requireContext(), this@TaskFragment)

    private fun checkNotificationPermission(): Boolean {
        /**Grant background permission if device manufacturer is chinese **/
        if (isDeviceChinese() && !getChineseManufacturerPermission(requireContext())) {
            dialogService.showChineseManufacturerDialog(requireContext()) {
                permissionService.grantChineseManufacturerPermission(requireContext())
            }
            return false
        }

        if (permissionService.checkPermission(AppPermission.Notification, requireContext()))
            return true
        else
            requestPermissionLauncher.launch(AppPermission.Notification.getString())
        return false
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) setAlarm()
        else snackBarService.showSimpleSnackBar(
            binding.root,
            getString(R.string.failed_to_set_an_alarm),
            btn = true,
            btnTxt = getString(R.string.try_again),
        ) { setAlarm() }
    }

    /** if value is negative means that alarm is off so TimePicker has to show current time **/
    private fun setAlarm() {
        if (checkNotificationPermission()) {
            val time = taskItem.alarm
            dialogService.showTimePicker(
                if (time.second < 0) now.min else time.second,
                if (time.first < 0) now.hour else time.first,
                requireContext()
            ) {
                val delay = DelayCounter.getDelay(taskItem, Pair(this.hour, this.min))
                // Set an alarm if given time is valid,if not show a snackBar
                if (delay >= 0) {
                    taskItem.alarm = Pair(this.hour, this.min)
                    ui.setAlarmUi()
                    viewModel.setTaskAlarm(delay, requireActivity(), taskItem)
                } else {
                    val failureReason: AlarmFailure = when {
                        taskItem.date.isUnavailable() -> DueDateUnavailable
                        (delay / DAY_TO_MILLISECONDS) >= 1 -> AlarmBeforeDueDate
                        else -> TaskInPast
                    }
                    alarmFailed(failureReason)
                }
            }
        }
    }

    private fun alarmFailed(failureReason: AlarmFailure) {
        val failureReasonTxt = when (failureReason) {
            TaskInPast -> getString(R.string.please_enter_a_valid_time)
            AlarmBeforeDueDate -> getString(R.string.task_due_date_is_in_the_past)
            DueDateUnavailable -> getString(R.string.task_date_is_unavailable)
        }

        snackBarService.showSimpleSnackBar(
            binding.root,
            failureReasonTxt,
            btn = true,
            btnTxt = getString(R.string.try_again)
        ) {
            setAlarm()
        }
    }

    override fun onPickCategory(category: UiCategory) {
        // Save old category id before changing it
        val oldCategory = taskItem.categoryId

        debugLog("category = $category")

        taskItem.categoryName = category.name
        taskItem.categoryId = category.id
        ui.setCategoryUi()

        // Some values(Like this one) should be updated as soon as possible
        // in order to avoid conflicts with other parts of the app
        lifecycleScope.launchOnIO { viewModel.updateItem(taskItem, oldCategory) }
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

    // Pick date event
    override fun onClicked(item: SimpleDate) {
        taskItem.date = item
        ui.setDateUi()
    }
}

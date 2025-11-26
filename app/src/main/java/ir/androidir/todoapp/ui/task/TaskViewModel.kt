package ir.androidir.todoapp.ui.task

import android.content.Context
import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import ir.androidir.todoapp.background.alarm.IAlarmService
import ir.androidir.todoapp.data.TaskRepetitionService
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.di.paging.taskPager
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.intent.IntentManager
import ir.androidir.todoapp.domain.model.TaskRepetition
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.recyclers.TaskAdapter
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import kotlinx.coroutines.flow.Flow

class TaskViewModel(
    private val taskRepository: ITaskRepository,
    private val categoryRepository: ICategoryRepository,
    private val alarmService: IAlarmService,
    private val pagingProvider: PagingProvider,
    private val intentManager: IntentManager,
    private val taskRepetition: TaskRepetitionService
) : ViewModel() {
    val visibleRecyclers: LiveData<Map<TaskLayouts, Boolean>> get() = taskRepository.visibleRecyclers
    var radioState = All
    var categoryFilter: UiCategory? = null      // null means no filter(all categories shown)
        set(value) {
            // set the category filter in repository so data will be filtered
            taskRepository.filterCategory = value
            field = value
        }

    private val _refreshTrigger = MutableLiveData(false)
    val refreshTrigger: LiveData<Boolean> = _refreshTrigger

    var recyclerItems: Flow<PagingData<UiTask>> =
        taskPager(viewModelScope, taskRepository, pagingProvider)

    var needsToRefresh = false

    var dateFilter: SimpleDate? = null      // null means no filter
        set(value) {
            taskRepository.dateFilter =
                value      // set the date filter in repository so data will be filtered
            field = value
        }

    val taskAdapters = mutableMapOf<TaskLayouts, TaskAdapter>()

    /**observing liveData is only possible on main thread**/
    @MainThread
    fun observeEvents() {
        // Refresh event =>
        _refreshTrigger.observeForever { shouldRefresh ->
            if (shouldRefresh) {
                // Update paging items in order to show new items
                viewModelScope.launchOnIO { setRecyclerVisibilities() }
                recyclerItems =
                    taskPager(viewModelScope, taskRepository, pagingProvider)
                _refreshTrigger.value = false // Reset trigger
            }
        }
    }

    /**Add new item and invalidate pagingSource to refresh data list**/
    suspend fun addItem(taskItem: TaskModel) = taskRepository.add(taskItem)
        .also { refreshCategoryTasks(taskItem) }

    suspend fun updateItem(taskItem: TaskModel, pastCategoryId: Int? = null) =
        taskRepository.update(taskItem)
            .also { refreshCategoryTasks(taskItem, pastCategoryId) }

    suspend fun markTask(item: UiTask) = taskRepository.markTask(item.id, item.isMarked)

    suspend fun checkTask(item: UiTask) = taskRepository.checkTask(item.id, item.isDone).also {
        if (item.date.onRepeat)
            taskRepetition.adjustTaskRepetition(TaskRepetition(item.id, item.date.repetitionRule))
    }

    fun triggerRefresh() = _refreshTrigger.postValue(true)

    /**First get the taskItem and after deleting it refresh category tasks **/
    suspend fun deleteItem(id: Int) {
        val taskItem = getTaskItem(id)
        taskRepository.delete(id).also { refreshCategoryTasks(taskItem) }
    }

    private suspend fun setRecyclerVisibilities(state: RadioState = radioState) =
        taskRepository.setVisibleRecyclers(radioState = state)

    suspend fun getTaskInfo() = taskRepository.getTaskInfo()

    suspend fun setRecyclersVisibility() =
        taskRepository.setVisibleRecyclers(radioState = radioState)

    /**Prevent loading data twice **/
    fun changeAdapterState(state: RadioState) {
        if (state != radioState) {
            radioState = state
            triggerRefresh()
        }
    }

    suspend fun getTaskItem(id: Int) = taskRepository.getItem(id)

    /** Schedule an alarm **/
    fun setTaskAlarm(delay: Long, context: Context, taskItem: TaskModel) =
        intentManager.alarmBroadcastPendingIntent(context, taskItem).let {
            alarmService.scheduleAlarm(context, it, delay)
        }

    private suspend fun refreshCategoryTasks(task: TaskModel, pastCategoryId: Int? = null) =
        categoryRepository.refreshCategoryTasks(
            taskRepository.getRawData(), task.categoryId, pastCategoryId, task.id
        )

    suspend fun getLastId(): Int =
        taskRepository.getRawData().maxOf { it.id ?: 0 }

}

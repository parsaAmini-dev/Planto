package ir.androidir.todoapp.ui.task

import android.content.Context
import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.di.paging.taskPager
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.service.module.AlarmService
import ir.androidir.todoapp.service.service.IServiceManager
import ir.androidir.todoapp.utils.constatns.INPUT_NAME_TASK
import ir.androidir.todoapp.utils.ext.launchOnIO
import kotlinx.coroutines.flow.Flow

class TaskViewModel(
    private val taskRepository: ITaskRepository,
    private val pagingProvider: PagingProvider,
    private val serviceManager: IServiceManager
) : ViewModel() {
    val visibleRecyclers: LiveData<Map<TaskLayouts, Boolean>> get() = taskRepository.visibleRecyclers
    var radioState = All
    var categoryFilter: UiCategory? = null      // null means no filter or all categories
        set(value) {
            taskRepository.filterCategory = value      // set the category filter in repository so data will be filtered
            field = value
        }

    private val _refreshTrigger = MutableLiveData(false)
    val refreshTrigger: LiveData<Boolean> = _refreshTrigger

    var recyclerItems: Flow<PagingData<UiTask>> =
        taskPager(viewModelScope, taskRepository, radioState, pagingProvider)

    var needsToRefresh = false

    /**observing a liveData is only possible on main thread**/
    @MainThread
    fun observeTriggerRefresh() = _refreshTrigger.observeForever { shouldRefresh ->
        if (shouldRefresh) {
            // Update paging items in order to show new items
            viewModelScope.launchOnIO { setRecyclerVisibilities() }
            recyclerItems =
                taskPager(viewModelScope, taskRepository, radioState, pagingProvider)
            _refreshTrigger.value = false // Reset trigger
        }
    }

    /**Add new item and invalidate pagingSource to refresh data list**/
    suspend fun addItem(taskItem: TaskModel) = taskRepository.add(taskItem)
    suspend fun updateItem(taskItem: TaskModel) = taskRepository.update(taskItem)    // create a new item by merging the old one with new one

    suspend fun markTask(item: UiTask) = taskRepository.markTask(item.id ?: 0, item.isMarked)

    suspend fun checkTask(item: UiTask) = taskRepository.checkTask(item.id ?: 0, item.isDone)

    fun triggerRefresh() = _refreshTrigger.postValue(true)

    suspend fun deleteItem(id: Int?) = taskRepository.delete(id)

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

    /**Start a service for alarm **/
    fun setTaskAlarm(delay: Long, context: Context, taskItem: TaskModel) =
        serviceManager.startService(AlarmService::class.java, delay, context) {
            this.putExtra(INPUT_NAME_TASK, taskItem)
        }
}

package ir.androidir.todoapp.ui.task

import androidx.annotation.MainThread
import androidx.datastore.preferences.protobuf.Internal.BooleanList
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toEntity
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toUi
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.di.paging.taskPager
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.ext.launchOnIO
import kotlinx.coroutines.flow.Flow

class TaskViewModel(
    private val taskRepository: ITaskRepository,
    private val pagingProvider: PagingProvider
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
            // update paging items so new items be showed
            viewModelScope.launchOnIO { setRecyclerVisibilities() }
            recyclerItems =
                taskPager(viewModelScope, taskRepository, radioState, pagingProvider)
            _refreshTrigger.value = false // Reset trigger
        }
    }

    /**Add new item and invalidate pagingSource to refresh data list**/
    suspend fun addItem(taskItem: UiTask) = taskRepository.add(taskItem.toEntity())
    suspend fun updateItem(taskItem: UiTask) =
        taskRepository.update(taskItem.toEntity(taskRepository.getItem(taskItem.id)))    // create a new item by merging the old one with new one

    suspend fun markTask(item: UiTask) = taskRepository.markTask(item.id ?: 0, item.isMarked)

    suspend fun checkTask(item: UiTask) = taskRepository.checkTask(item.id ?: 0, item.isDone)

    fun triggerRefresh() = _refreshTrigger.postValue(true)

    suspend fun deleteItem(id: Int?) = taskRepository.delete(id)

    private suspend fun setRecyclerVisibilities(state: RadioState = radioState) =
        taskRepository.setVisibleRecyclers(radioState = state)

    suspend fun getTaskInfo() = taskRepository.getTaskInfo()

    suspend fun setRecyclersVisibility() =
        taskRepository.setVisibleRecyclers(radioState = radioState)

    fun changeAdapterState(state: RadioState) {
        radioState = state
        triggerRefresh()
    }

    suspend fun getTaskItem(id: Int) = taskRepository.getItem(id).toUi()
}

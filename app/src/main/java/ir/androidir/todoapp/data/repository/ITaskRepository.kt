package ir.androidir.todoapp.data.repository

import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.info.TaskInfo
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.domain.response.TaskResponse

interface ITaskRepository : BaseRepository<UiTask, TaskModel> {
    val visibleRecyclers: MutableLiveData<Map<TaskLayouts, Boolean>>
        get() = MutableLiveData(
            mapOf(
                TaskLayouts.Today to true,
                TaskLayouts.Past to true,
                TaskLayouts.Future to true,
                TaskLayouts.DoneTasks to true,
            )
        )
    var filterCategory: UiCategory?

    suspend fun getAllTasks(page: Int, pageSize: Int, state: RadioState): TaskResponse

    // mark or unmark task item
    suspend fun markTask(id: Int, value: Boolean)

    // check or uncheck task item
    suspend fun checkTask(id: Int, value: Boolean)

    suspend fun getTaskInfo(): TaskInfo

    suspend fun setVisibleRecyclers(data: List<UiTask>? = null, radioState: RadioState)
}
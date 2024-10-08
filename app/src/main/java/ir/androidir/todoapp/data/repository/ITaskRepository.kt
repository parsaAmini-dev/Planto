package ir.androidir.todoapp.data.repository

import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.info.TaskInfo
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.domain.response.TaskResponse
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.*
import ir.androidir.todoapp.domain.enums.TaskTime

interface ITaskRepository : BaseRepository<UiTask, TaskModel> {
    val visibleRecyclers: MutableLiveData<Map<TaskTime, Boolean>>
    val isDoneVisible: MutableLiveData<Boolean>

    suspend fun getAllTasks(page: Int, pageSize: Int, state: RadioState): TaskResponse

    // mark or unmark task item
    suspend fun markTask(id: Int, value: Boolean)

    // check or uncheck task item
    suspend fun checkTask(id: Int, value: Boolean)

    suspend fun setRecyclerTaskTimes(list: List<UiTask>? = null,state: RadioState = All)

    suspend fun getTaskInfo() :TaskInfo
}
package ir.androidir.todoapp.data.repository

import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toEntity
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toUi
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.local.localDatasource.ITaskLocalDataSource
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.Done
import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.domain.info.TaskInfo
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.domain.response.TaskResponse
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.sortTasks
import ir.androidir.todoapp.utils.ext.toUiTaskList
import ir.androidir.todoapp.utils.simpleDate.toTaskTime

class TaskRepository(
    private val dataSource: ITaskLocalDataSource
) : ITaskRepository {
    override val visibleRecyclers = MutableLiveData(
        mapOf(
            TaskTime.Present to false,
            TaskTime.Past to false,
            TaskTime.Future to false
        )
    )
    override val isDoneVisible: MutableLiveData<Boolean> = MutableLiveData(false)

    override suspend fun getAllTasks(
        page: Int,
        pageSize: Int,
        state: RadioState
    ): TaskResponse {
        val offset = (page - 1) * pageSize
        val items = dataSource.getAllTasks(page, offset)
        val hasNextPage = (offset + items.size) < items.size

        setRecyclerTaskTimes(items.toUiTaskList(), state)

        return TaskResponse(items.toUiTaskList().sortTasks(), hasNextPage)
    }

    override suspend fun markTask(id: Int, value: Boolean) = dataSource.markTask(id, value)
    override suspend fun checkTask(id: Int, value: Boolean) = dataSource.checkTask(id, value)

    override suspend fun getAll(): List<UiTask> =
        dataSource.getAll().map { it.toUi() }

    override suspend fun getItem(id: Int?): TaskModel = dataSource.getItem(id)
    override suspend fun add(model: TaskModel) = dataSource.add(model)
    override suspend fun update(model: UiTask) = dataSource.update(model.toEntity(this))
    override suspend fun delete(id: Int?) = dataSource.delete(id)

    // set true value for recycler layouts if items in that task time is available
    override suspend fun setRecyclerTaskTimes(list: List<UiTask>?, state: RadioState) {
        val dataList: List<UiTask> = if (list.isNotNull()) list!!
        else getAll()

        var today = false  //Today
        var past = false  //Previous
        var future = false  //Future

        var done = false //Done tasks

        dataList.forEach {
            when (it.date.toTaskTime()) {
                TaskTime.Present -> if (!it.isDone) today = true
                TaskTime.Past -> if (!it.isDone) past = true
                TaskTime.Future -> if (!it.isDone) future = true
            }
        }

        // set done tasks recycler view visibility
        dataList.forEach {
            if (it.isDone)
                done = true
        }


        // set visibility based on given radio state
        today = if (today) state != Done else false
        past = if (past) state != Done else false
        future = if (future) state != Done else false


        // post values for recycler views visibility

        isDoneVisible.postValue(done)

        visibleRecyclers.postValue(
            mapOf(
                TaskTime.Present to today,
                TaskTime.Past to past,
                TaskTime.Future to future,
            )
        )
    }

    override suspend fun getTaskInfo(): TaskInfo {
        val dataList = getAll()

        var allCount = 0
        var doingCount = 0
        var doneCount = 0

        dataList.forEach {
            allCount++
            if (it.isDone) doneCount++
            else doingCount++
        }
        return TaskInfo(allCount, doingCount, doneCount)
    }
}
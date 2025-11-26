package ir.androidir.todoapp.data.repository

import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toEntity
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toUi
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.local.localDatasource.ITaskLocalDataSource
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.RadioState.All
import ir.androidir.todoapp.domain.enums.RadioState.Doing
import ir.androidir.todoapp.domain.enums.RadioState.Done
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.TaskInfo
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.ext.filterCategory
import ir.androidir.todoapp.utils.ext.filterDate
import ir.androidir.todoapp.utils.ext.isNull
import ir.androidir.todoapp.utils.ext.sortTasks
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.isAfter
import ir.androidir.todoapp.utils.simpleDate.isBefore
import ir.androidir.todoapp.utils.simpleDate.now

class TaskRepository(
    private val dataSource: ITaskLocalDataSource
) : ITaskRepository {
    override val visibleRecyclers = MutableLiveData(
        mapOf(
            TaskLayouts.Today to false,
            TaskLayouts.Past to false,
            TaskLayouts.Future to false,
            TaskLayouts.DoneTasks to false,
        )
    )
    override var filterCategory: UiCategory? = null
    override var dateFilter: SimpleDate? = null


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

    override suspend fun setVisibleRecyclers(
        data: List<UiTask>?,
        radioState: RadioState
    ) {
        val allData = if (data.isNull()) getAll() else data!!
        val map = mutableMapOf<TaskLayouts, Boolean>()

        when (radioState) {
            Doing -> {
                val filteredData = allData.filter { !it.isDone }
                var today = false
                var past = false
                var future = false

                filteredData.forEach {
                    when {
                        it.date.isDateNone() -> future = true
                        it.date.isNow() -> today = true
                        it.date.isBefore(now) -> past = true
                        it.date.isAfter(now) -> future = true
                    }
                }

                map[TaskLayouts.Today] = today
                map[TaskLayouts.Past] = past
                map[TaskLayouts.Future] = future
                map[TaskLayouts.DoneTasks] = false
            }

            Done -> map[TaskLayouts.DoneTasks] = allData.any { it.isDone }
            All -> {
                var today = false
                var past = false
                var future = false
                var done = false

                allData.forEach {
                    if (it.isDone) done = true
                    else {
                        when {
                            it.date.isNow() -> today = true
                            it.date.isDateNone() -> future = true
                            it.date.isBefore(now) -> past = true
                            it.date.isAfter(now) -> future = true
                        }
                    }
                }

                map[TaskLayouts.Today] = today
                map[TaskLayouts.Past] = past
                map[TaskLayouts.Future] = future
                map[TaskLayouts.DoneTasks] = done
            }
        }
        visibleRecyclers.postValue(map)
    }

    override suspend fun deleteCategoryFromTasks(categoryId: Int) {
        val updatingTasks = arrayListOf<UiTask>()
        getAll().forEach { if (it.categoryId == categoryId) updatingTasks.add(it) }

        updatingTasks.forEach {
            it.categoryId = 0      // set each task's category to NoCategory
            it.category = null
            update(it.toEntity(getItem(it.id)))     // Avoid removing some values
        }
    }

    override suspend fun updateTasksInCategory(categoryId: Int, newCategory: CategoryModel) {
        getAll().forEach {
            if (it.categoryId == categoryId) {
                val task = getItem(it.id)
                task.categoryId = newCategory.id!!
                task.categoryName = newCategory.name
                update(task)
            }
        }
    }

    override suspend fun markTask(id: Int, value: Boolean) = dataSource.markTask(id, value)
    override suspend fun checkTask(id: Int, value: Boolean) = dataSource.checkTask(id, value)
    override suspend fun getRawData(): List<TaskModel> = dataSource.getAll()
    override suspend fun getAll(): List<UiTask> =
        dataSource.getAll().map { it.toUi() }.filterCategory(filterCategory).filterDate(dateFilter)
            .sortTasks()
    override suspend fun getItem(id: Int): TaskModel =
        if ((id) > 0) dataSource.getItem(id) else TaskModel()        // make a new item if the passed id is < 0
    override suspend fun add(model: TaskModel) = dataSource.add(model)
    override suspend fun update(model: TaskModel) = dataSource.update(model)
    override suspend fun delete(id: Int) = dataSource.delete(id)
}

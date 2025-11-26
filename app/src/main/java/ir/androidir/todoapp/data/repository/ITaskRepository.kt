package ir.androidir.todoapp.data.repository

import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.TaskInfo
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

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
    var dateFilter: SimpleDate?

    suspend fun getRawData() :List<TaskModel>

    // mark or unmark task item
    suspend fun markTask(id: Int, value: Boolean)

    // check or uncheck task item
    suspend fun checkTask(id: Int, value: Boolean)

    suspend fun getTaskInfo(): TaskInfo

    suspend fun setVisibleRecyclers(data: List<UiTask>? = null, radioState: RadioState)

    suspend fun deleteCategoryFromTasks(categoryId: Int)

    suspend fun updateTasksInCategory(categoryId: Int,newCategory: CategoryModel)
}
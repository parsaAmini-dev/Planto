package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.model.UiCategory

interface ICategoryRepository : BaseRepository<UiCategory, CategoryModel> {
    suspend fun refreshCategoryTasks(
        tasks: List<TaskModel>,
        categoryId: Int,
        pastCategoryId: Int? = null,
        taskId: Int? = null
    )
}
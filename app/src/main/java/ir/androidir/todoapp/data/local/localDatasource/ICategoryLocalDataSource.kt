package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.CategoryModel

interface ICategoryLocalDataSource : BaseLocalDataSource<CategoryModel> {
    suspend fun updateTasksOfCategory(categoryId: Int, tasks: ArrayList<Int>)
}
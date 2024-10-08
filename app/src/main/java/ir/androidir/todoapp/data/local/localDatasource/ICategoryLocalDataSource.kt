package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.CategoryModel

interface ICategoryLocalDataSource : BaseLocalDataSource<CategoryModel> {
    suspend fun getAllCategories(page: Int, pageSize: Int): List<CategoryModel>
}
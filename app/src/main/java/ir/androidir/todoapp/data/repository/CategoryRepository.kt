package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import ir.androidir.todoapp.data.local.localDatasource.CategoryLocalDataSource
import kotlinx.coroutines.flow.Flow

class CategoryRepository(private val dataSource: CategoryLocalDataSource) : ICategoryRepository {
    override suspend fun getAll(): Flow<List<CategoryModel>> = dataSource.getAll()
    override suspend fun getItem(id: Int?): Flow<CategoryModel> = dataSource.getItem(id)
    override suspend fun add(model: CategoryModel) = dataSource.add(model)
    override suspend fun update(model: CategoryModel) = dataSource.update(model)
    override suspend fun delete(model: CategoryModel) = dataSource.delete(model)
}
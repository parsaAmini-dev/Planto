package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.localDatabase.dao.CategoryDao
import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import kotlinx.coroutines.flow.Flow


class CategoryLocalDataSource(private val dao: CategoryDao) : ICategoryLocalDataSource {
    override suspend fun getAll(): Flow<List<CategoryModel>> = dao.selectAll()
    override suspend fun getItem(id: Int?): Flow<CategoryModel> = dao.selectItem(id)
    override suspend fun add(model: CategoryModel) = dao.insert(model)
    override suspend fun update(model: CategoryModel) = dao.update(model)
    override suspend fun delete(model: CategoryModel) = dao.delete(model)
}
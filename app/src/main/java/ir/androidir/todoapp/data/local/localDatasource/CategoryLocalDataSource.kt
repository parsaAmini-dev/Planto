package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.di.databaseservice.IDatabaseService

class CategoryLocalDataSource(databaseService: IDatabaseService) : ICategoryLocalDataSource {
    private val dao = databaseService.provideCategoryDao()
    override suspend fun updateTasksOfCategory(categoryId: Int, tasks: ArrayList<Int>) =
        dao.updateTasksOfCategory(categoryId, tasks)

    override suspend fun getAll(): List<CategoryModel> = dao.selectAll()
    override suspend fun getItem(id: Int): CategoryModel = dao.selectItem(id)
    override suspend fun add(model: CategoryModel) = dao.insert(model)
    override suspend fun update(model: CategoryModel) = dao.update(model)
    override suspend fun delete(id: Int) = dao.delete(id)
}
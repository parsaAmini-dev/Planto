package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.mapper.CategoryMapper.toUi
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.local.localDatasource.ICategoryLocalDataSource
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.utils.ext.isNotNull

class CategoryRepository(private val dataSource: ICategoryLocalDataSource) : ICategoryRepository {
    override suspend fun getAll(): List<UiCategory> =
        dataSource.getAll().map { it.toUi() }

    override suspend fun getItem(id: Int): CategoryModel = dataSource.getItem(id)
    override suspend fun add(model: CategoryModel) = dataSource.add(model)
    override suspend fun update(model: CategoryModel) = dataSource.update(model)
    override suspend fun delete(id: Int) = dataSource.delete(id)

    override suspend fun refreshCategoryTasks(
        tasks: List<TaskModel>,
        categoryId: Int,
        pastCategoryId: Int?
    ) {
        val category = getItem(categoryId).apply { taskIds.clear() }
        tasks.forEach {
            if (it.categoryId == categoryId && it.id != null) category.taskIds.add(it.id)
        }
        category.tasksCount = category.taskIds.size.toLong()

        // Remove task from its old category if the category is updated
        if (pastCategoryId.isNotNull()) {
            val pastCategory = getItem(pastCategoryId!!).apply { taskIds.clear() }
            tasks.forEach {
                if (it.categoryId == pastCategoryId && it.id != null) pastCategory.taskIds.remove(it.id)
            }
            pastCategory.tasksCount = pastCategory.taskIds.size.toLong()

            dataSource.update(pastCategory)
        }

        dataSource.update(category)
    }
}

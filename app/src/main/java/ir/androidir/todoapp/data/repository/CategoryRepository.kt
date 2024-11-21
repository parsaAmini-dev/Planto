package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.mapper.CategoryMapper.toEntity
import ir.androidir.todoapp.data.local.database.mapper.CategoryMapper.toUi
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.localDatasource.ICategoryLocalDataSource
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.response.CategoryResponse
import ir.androidir.todoapp.utils.ext.toUiCategoryList

class CategoryRepository(private val dataSource: ICategoryLocalDataSource) : ICategoryRepository {
    override suspend fun getAllCategories(page: Int, pageSize: Int): CategoryResponse {
        val offset = (page - 1) * pageSize

        val items = dataSource.getAllCategories(page, offset)
        val hasNextPage = (offset + items.size) < items.size

        return CategoryResponse(items.toUiCategoryList(), hasNextPage)
    }

    override suspend fun getAll(): List<UiCategory> =
        dataSource.getAll().map { it.toUi() }

    override suspend fun getItem(id: Int?): CategoryModel = dataSource.getItem(id)
    override suspend fun add(model: CategoryModel) = dataSource.add(model)
    override suspend fun update(model: CategoryModel) = dataSource.update(model)
    override suspend fun delete(id: Int?) = dataSource.delete(id)
}
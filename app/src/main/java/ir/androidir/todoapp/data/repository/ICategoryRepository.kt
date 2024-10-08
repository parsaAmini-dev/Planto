package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.response.CategoryResponse

interface ICategoryRepository : BaseRepository<UiCategory, CategoryModel> {
    suspend fun getAllCategories(page: Int, pageSize: Int) :CategoryResponse
}
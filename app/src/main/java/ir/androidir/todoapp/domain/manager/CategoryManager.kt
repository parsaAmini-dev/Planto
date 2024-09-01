package ir.androidir.todoapp.domain.manager

import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import ir.androidir.todoapp.data.repository.CategoryRepository
import kotlinx.coroutines.flow.Flow

class CategoryManager(private val categoryRepository: CategoryRepository) : ICategoryManager {
    override suspend fun getAll(): Flow<List<CategoryModel>> = categoryRepository.getAll()
    override suspend fun getItem(id: Int?): Flow<CategoryModel> = categoryRepository.getItem(id)
    override suspend fun add(model: CategoryModel) = categoryRepository.add(model)
    override suspend fun update(model: CategoryModel) = categoryRepository.update(model)
    override suspend fun delete(model: CategoryModel) = categoryRepository.delete(model)
}
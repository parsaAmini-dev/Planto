package ir.androidir.todoapp.data.local.database.mapper

import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.repository.CategoryRepository
import ir.androidir.todoapp.domain.model.UiCategory

object CategoryMapper {
    fun CategoryModel.toUi(): UiCategory =
        UiCategory(
            this.id ?: -1,
            this.name,
            this.picId,
            this.picColor,
            this.tasksCount
        )

    suspend fun UiCategory.toEntity(categoryRepository: CategoryRepository): CategoryModel =
        categoryRepository.getItem(this.id)

}
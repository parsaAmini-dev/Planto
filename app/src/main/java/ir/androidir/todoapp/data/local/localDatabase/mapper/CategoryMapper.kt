package ir.androidir.todoapp.data.local.localDatabase.mapper

import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import ir.androidir.todoapp.data.repository.CategoryRepository
import ir.androidir.todoapp.domain.uimodel.UiCategory
import kotlinx.coroutines.flow.lastOrNull

object CategoryMapper {
    fun CategoryModel.toUiCategory(): UiCategory =
        UiCategory(
            this.id ?: -1,
            this.name,
            this.picId,
            this.picColor,
            this.tasksCount
        )

    suspend fun UiCategory.toCategoryModel(categoryRepository: CategoryRepository): CategoryModel? =
        categoryRepository.getItem(this.id).lastOrNull()

}
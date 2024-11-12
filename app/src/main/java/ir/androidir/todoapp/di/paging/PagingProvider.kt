package ir.androidir.todoapp.di.paging

import ir.androidir.todoapp.data.pagingsource.CategoryPagingSource
import ir.androidir.todoapp.data.pagingsource.TaskPagingSource
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiCategory

object PagingProvider {
    /**PagingSources need to be reloaded/invalidated.Coin cannot do that properly so we have to provide them manually **/
    fun provideTaskPagingSource(repository: ITaskRepository, state: RadioState) =
        TaskPagingSource(repository, state)

    fun provideCategoryPagingSource(repository: ICategoryRepository) =
        CategoryPagingSource(repository)
}
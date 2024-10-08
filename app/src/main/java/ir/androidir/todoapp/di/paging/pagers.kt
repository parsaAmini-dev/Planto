package ir.androidir.todoapp.di.paging

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.constatns.PAGE_SIZE
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow

val taskPager: (
    scope: CoroutineScope,
    repo: ITaskRepository,
    state: RadioState,
    pagingProvider: PagingProvider
) -> Flow<PagingData<UiTask>> =
    { scope, repo, state, provider ->
        Pager(config = PagingConfig(
            pageSize = PAGE_SIZE, enablePlaceholders = false
        ),
            pagingSourceFactory = {
                provider.provideTaskPagingSource(
                    repo,
                    state
                )
            }).flow.cachedIn(scope)
    }

val categoryPager: (
    scope: CoroutineScope,
    repo: ICategoryRepository,
    pagingProvider: PagingProvider
) -> Flow<PagingData<UiCategory>> =
    { scope, repo, provider ->
        Pager(config = PagingConfig(
            pageSize = PAGE_SIZE, enablePlaceholders = false
        ),
            pagingSourceFactory = {
                provider.provideCategoryPagingSource(repo)
            }).flow.cachedIn(scope)
    }

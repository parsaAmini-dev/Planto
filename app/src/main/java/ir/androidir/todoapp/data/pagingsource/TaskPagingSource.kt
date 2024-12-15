package ir.androidir.todoapp.data.pagingsource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.constatns.STARTING_KEY
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.errorLog

class TaskPagingSource(
    private val taskRepository: ITaskRepository,
    private val state: RadioState
) :
    PagingSource<Int, UiTask>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UiTask> {
        val page = params.key ?: STARTING_KEY

        return try {
            val entities =
                taskRepository.getAllTasks(params.loadSize, page * params.loadSize, state)

            LoadResult.Page(
                data = entities.items,
                prevKey = if (page > 0) page - 1 else null,
                nextKey = if (entities.hasNextPage) page + 1 else null
            )
        } catch (e: Exception) {
            errorLog(e.message ?: "")
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, UiTask>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
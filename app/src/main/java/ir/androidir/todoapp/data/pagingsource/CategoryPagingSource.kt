package ir.androidir.todoapp.data.pagingsource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.utils.constatns.STARTING_KEY
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.errorLog
import ir.androidir.todoapp.utils.ext.toArrayList

class CategoryPagingSource(
    private val categoryRepository: ICategoryRepository,
    private val allBtnEnabled: Boolean = true
) :
    PagingSource<Int, UiCategory>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UiCategory> {
        val page = params.key ?: STARTING_KEY

        return try {
            val entities =
                categoryRepository.getAllCategories(params.loadSize, page * params.loadSize)

            if (allBtnEnabled)
                entities.items.toArrayList().apply { add(0,UiCategory(0,"All")) }
                    .also { entities.items = it }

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

    override fun getRefreshKey(state: PagingState<Int, UiCategory>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
        }
    }
}
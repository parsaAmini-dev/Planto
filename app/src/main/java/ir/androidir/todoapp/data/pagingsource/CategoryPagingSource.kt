package ir.androidir.todoapp.data.pagingsource

import androidx.paging.PagingSource
import androidx.paging.PagingState
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.utils.constatns.STARTING_KEY
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.errorLog
import ir.androidir.todoapp.utils.ext.toArrayList
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CategoryPagingSource(
    private val categoryRepository: ICategoryRepository,
    private val allBtnEnabled: Boolean = true   // If enabled, an item for "All" will be on the list
) :
    PagingSource<Int, UiCategory>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, UiCategory> =
        withContext(Dispatchers.IO) {
        val page = params.key ?: STARTING_KEY
            var entities = categoryRepository.getAll()

            try {

                if (!allBtnEnabled) entities.toArrayList()
                    .apply { forEach { item -> if (item.id == 0) remove(item) } }   // Remove item all from the list
                    .also { entities = it }

            LoadResult.Page(
                data = entities,
                prevKey = if (page > 0) page - 1 else null,
                nextKey = null
            )
        } catch (e: Exception) {
            errorLog("Paging failed = " + e.message)
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, UiCategory>): Int? =
        state.anchorPosition?.let { anchorPosition ->
            state.closestPageToPosition(anchorPosition)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchorPosition)?.nextKey?.minus(1)
    }
}
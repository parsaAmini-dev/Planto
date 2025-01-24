package ir.androidir.todoapp.ui.category

import androidx.annotation.MainThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import ir.androidir.todoapp.data.local.database.mapper.TaskMapper.toEntity
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.di.paging.categoryPager
import ir.androidir.todoapp.domain.model.UiCategory
import kotlinx.coroutines.flow.Flow

class CategoryViewModel(
    private val pagingProvider: PagingProvider,
    private val categoryRepository: ICategoryRepository,
    private val taskRepository: ITaskRepository
) : ViewModel() {
    private val _refreshTrigger = MutableLiveData(false)
    private val _adapterRefresh = MutableLiveData(false)
    val adapterRefresh: LiveData<Boolean> get() = _adapterRefresh

    var recyclerItems: Flow<PagingData<UiCategory>> =
        categoryPager(viewModelScope, categoryRepository, pagingProvider)

    private val _onPickColor = MutableLiveData(0)
    val onPickColor :LiveData<Int> get() = _onPickColor

    /**observing a liveData is only possible on main thread**/
    @MainThread
    fun observeTriggerRefresh() = _refreshTrigger.observeForever { shouldRefresh ->
        if (shouldRefresh) {
            // Update paging items in order to show new items
            _adapterRefresh.postValue(true)
            recyclerItems =
                categoryPager(viewModelScope, categoryRepository, pagingProvider)
            _refreshTrigger.value = false // Reset trigger
        }
    }

    suspend fun addCategory(category: CategoryModel) = categoryRepository.add(category)
    suspend fun updateCategory(category: CategoryModel) = categoryRepository.update(category).also {
        taskRepository.updateTasksInCategory(category.id!!, category)
    }

    suspend fun getCategory(id: Int): CategoryModel = categoryRepository.getItem(id)
    suspend fun deleteCategory(id: Int) {
        categoryRepository.delete(id)
        taskRepository.deleteCategoryFromTasks(id)
        categoryRepository.refreshCategoryTasks(taskRepository.getAll().map { it.toEntity() }, 0)
    }

    fun triggerRefresh() = _refreshTrigger.postValue(true)

    fun pickColor(color: Int) = _onPickColor.postValue(color)
}
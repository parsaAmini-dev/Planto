package ir.androidir.todoapp.ui.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.di.paging.categoryPager
import ir.androidir.todoapp.domain.model.UiCategory
import kotlinx.coroutines.flow.Flow

class CategoryViewModel(
    pagingProvider: PagingProvider, categoryRepository: ICategoryRepository
) : ViewModel() {
    var recyclerItems: Flow<PagingData<UiCategory>> =
        categoryPager(viewModelScope, categoryRepository, pagingProvider)
}
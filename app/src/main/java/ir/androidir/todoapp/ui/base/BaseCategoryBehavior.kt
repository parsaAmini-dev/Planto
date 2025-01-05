package ir.androidir.todoapp.ui.base

import ir.androidir.todoapp.ui.category.CategoryViewModel

interface BaseCategoryBehavior {
    /** Fetch new data before showing fragment**/
    fun fetchNewData(viewModel: CategoryViewModel) = viewModel.triggerRefresh()
}
package ir.androidir.todoapp.domain.response

import ir.androidir.todoapp.domain.model.UiCategory

data class CategoryResponse(
    var items: List<UiCategory>,
    val hasNextPage: Boolean
)
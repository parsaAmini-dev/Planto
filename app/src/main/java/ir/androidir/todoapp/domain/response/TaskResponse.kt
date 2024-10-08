package ir.androidir.todoapp.domain.response

import ir.androidir.todoapp.domain.model.UiTask

data class TaskResponse(
    val items: List<UiTask>,
    val hasNextPage: Boolean
)

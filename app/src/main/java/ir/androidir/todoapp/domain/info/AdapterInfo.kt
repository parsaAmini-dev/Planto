package ir.androidir.todoapp.domain.info

import ir.androidir.todoapp.domain.model.TaskHeader
import ir.androidir.todoapp.ui.adapter.TaskAdapter

data class AdapterInfo(
    val adapter: TaskAdapter,
    val header: TaskHeader
)
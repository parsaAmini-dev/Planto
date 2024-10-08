package ir.androidir.todoapp.domain.model

import ir.androidir.todoapp.domain.enums.TaskTime

data class TaskDataInfo(
    val id: Int,
    val isDone: Boolean,
    val time: TaskTime
)

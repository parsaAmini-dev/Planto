package ir.androidir.todoapp.domain.model

import ir.androidir.todoapp.utils.calendar.Days

data class TaskRepetition(
    val taskId: Int,
    var repetition: List<Days>
)

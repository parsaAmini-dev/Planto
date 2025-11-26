package ir.androidir.todoapp.data

import ir.androidir.todoapp.domain.model.TaskRepetition

interface TaskRepetitionService {
    suspend fun adjustTaskRepetition(taskRepetition: TaskRepetition)
}

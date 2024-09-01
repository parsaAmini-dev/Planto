package ir.androidir.todoapp.data.local.localDatabase.mapper

import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import ir.androidir.todoapp.data.repository.TaskRepository
import ir.androidir.todoapp.domain.uimodel.UiTask
import kotlinx.coroutines.flow.last
import kotlinx.coroutines.flow.lastOrNull

object TaskMapper {
    fun TaskModel.toUi(): UiTask =
        UiTask(
            this.id,
            this.title,
            this.body,
            this.date?.toString(),
            this.alarm != null,
            this.noteId != null
        )

    suspend fun UiTask.toEntity(taskRepository: TaskRepository): TaskModel? =
        taskRepository.getItem(this.id).lastOrNull()
}
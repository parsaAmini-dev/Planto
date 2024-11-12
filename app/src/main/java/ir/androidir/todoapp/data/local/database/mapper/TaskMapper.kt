package ir.androidir.todoapp.data.local.database.mapper

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.utils.ext.debugLog

object TaskMapper {
    fun TaskModel.toUi(): UiTask =
        UiTask(
            this.id,
            this.isDone,
            this.title,
            this.categoryName,
            this.categoryId,
            this.date,
            this.alarm != null,
            this.noteId != null,
            this.isMarked
        )

    suspend fun UiTask.toEntity(taskRepository: ITaskRepository): TaskModel =
        taskRepository.getItem(this.id)
}
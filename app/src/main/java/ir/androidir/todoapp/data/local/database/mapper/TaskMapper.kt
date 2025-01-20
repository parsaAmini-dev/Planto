package ir.androidir.todoapp.data.local.database.mapper

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.domain.model.UiTask

object TaskMapper {
    fun TaskModel.toUi(): UiTask =
        UiTask(
            this.id ?: -1,
            this.isDone,
            this.title,
            this.categoryName,
            this.categoryId,
            this.date,
            this.alarm.first.or(alarm.second) > 0,
            this.noteId > 0,
            this.isMarked
        )

    /**This function needs the original taskModel for mapping the item,otherwise values like alarm will be null  **/
    fun UiTask.toEntity(item: TaskModel = TaskModel()): TaskModel = TaskModel(
        this.id,
        this.isDone,
        this.title,
        this.categoryId,
        this.category,
        this.date,
        item.alarm, item.noteId,    // these values can be removed
        this.isMarked
    )

}
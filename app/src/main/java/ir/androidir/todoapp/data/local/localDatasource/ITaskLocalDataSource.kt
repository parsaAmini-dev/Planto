package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.TaskModel

interface ITaskLocalDataSource : BaseLocalDataSource<TaskModel> {
    suspend fun markTask(id: Int, value: Boolean)
    suspend fun checkTask(id: Int, value: Boolean)
}

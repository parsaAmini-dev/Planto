package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.TaskModel

interface ITaskLocalDataSource : BaseLocalDataSource<TaskModel> {
    suspend fun getAllTasks(page: Int, pageSize: Int): List<TaskModel>
    suspend fun markTask(id: Int, value: Boolean)
    suspend fun checkTask(id: Int, value: Boolean)
}

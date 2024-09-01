package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import ir.androidir.todoapp.data.local.localDatasource.TaskLocalDataSource
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val dataSource: TaskLocalDataSource) : ITaskRepository {
    override suspend fun getAll(): Flow<List<TaskModel>> = dataSource.getAll()
    override suspend fun getItem(id: Int?): Flow<TaskModel> = dataSource.getItem(id)
    override suspend fun add(model: TaskModel) = dataSource.add(model)
    override suspend fun update(model: TaskModel) = dataSource.update(model)
    override suspend fun delete(model: TaskModel) = dataSource.delete(model)
}
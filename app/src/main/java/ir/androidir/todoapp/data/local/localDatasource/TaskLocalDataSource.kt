package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.localDatabase.dao.TaskDao
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import kotlinx.coroutines.flow.Flow

class TaskLocalDataSource(private val dao: TaskDao) :ITaskLocalDataSource {
    override suspend fun getAll(): Flow<List<TaskModel>> = dao.selectAll()
    override suspend fun getItem(id: Int?): Flow<TaskModel> = dao.selectItem(id)
    override suspend fun add(model: TaskModel) = dao.insert(model)
    override suspend fun update(model: TaskModel) = dao.update(model)
    override suspend fun delete(model: TaskModel) = dao.delete(model)
}
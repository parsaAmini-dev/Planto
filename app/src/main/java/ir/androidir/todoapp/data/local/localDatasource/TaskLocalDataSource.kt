package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.di.databaseservice.IDatabaseService
import ir.androidir.todoapp.utils.ext.debugLog
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

class TaskLocalDataSource(databaseService: IDatabaseService) : ITaskLocalDataSource {
    private val dao = databaseService.provideTaskDao()

    override suspend fun getAllTasks(page: Int, pageSize: Int): List<TaskModel> =
        dao.selectAllPaging(page, pageSize)

    override suspend fun markTask(id: Int, value: Boolean) = dao.markTask(id, value)
    override suspend fun checkTask(id: Int, value: Boolean) = dao.checkTask(id, value)

    override suspend fun getAll(): List<TaskModel> = dao.selectAll()

    override suspend fun getItem(id: Int?): TaskModel = dao.selectItem(id)
    override suspend fun add(model: TaskModel) = dao.insert(model)
    override suspend fun update(model: TaskModel) = dao.update(model)
    override suspend fun delete(id: Int?) = dao.delete(id)
}
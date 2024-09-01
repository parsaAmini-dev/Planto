package ir.androidir.todoapp.domain.manager

import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import ir.androidir.todoapp.data.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

class TaskManager(private val taskRepository: TaskRepository) : ITaskManager {
    override suspend fun getAll(): Flow<List<TaskModel>> = taskRepository.getAll()
    override suspend fun getItem(id: Int?): Flow<TaskModel> = taskRepository.getItem(id)
    override suspend fun add(model: TaskModel) = taskRepository.add(model)
    override suspend fun update(model: TaskModel) = taskRepository.update(model)
    override suspend fun delete(model: TaskModel) = taskRepository.delete(model)
}
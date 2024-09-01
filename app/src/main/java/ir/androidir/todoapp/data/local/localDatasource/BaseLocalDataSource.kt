package ir.androidir.todoapp.data.local.localDatasource

import kotlinx.coroutines.flow.Flow

interface BaseLocalDataSource<T> {
    suspend fun getAll(): Flow<List<T>>
    suspend fun getItem(id: Int?): Flow<T>
    suspend fun add(model: T)
    suspend fun update(model: T)
    suspend fun delete(model: T)
}
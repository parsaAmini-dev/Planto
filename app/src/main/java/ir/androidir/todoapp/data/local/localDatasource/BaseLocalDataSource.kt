package ir.androidir.todoapp.data.local.localDatasource

interface BaseLocalDataSource<T> {
    suspend fun getAll(): List<T>
    suspend fun getItem(id: Int?): T
    suspend fun add(model: T)
    suspend fun update(model: T)
    suspend fun delete(id: Int?)
}
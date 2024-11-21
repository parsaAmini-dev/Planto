package ir.androidir.todoapp.data.repository

// T => Ui   I => Model
interface BaseRepository<T, I> {
    suspend fun getAll(): List<T>
    suspend fun getItem(id: Int?): I
    suspend fun add(model: I)
    suspend fun update(model: I)
    suspend fun delete(id:Int?)
}
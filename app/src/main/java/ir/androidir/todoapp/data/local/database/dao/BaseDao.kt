package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Update

@Dao
interface BaseDao<T> {
    @Insert
    suspend fun insert(model: T)

    @Update
    suspend fun update(model: T)

    @Delete
    suspend fun delete(model: T)
}
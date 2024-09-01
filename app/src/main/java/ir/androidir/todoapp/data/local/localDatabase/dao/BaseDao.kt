package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BaseDao<T> {
    @Insert
    suspend fun insert(model: T)

    @Update
    suspend fun update(model: T)

    @Delete
    suspend fun delete(model: T)
}
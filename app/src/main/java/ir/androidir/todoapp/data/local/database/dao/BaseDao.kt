package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.utils.ext.debugLog

@Dao
interface BaseDao<T> {
    @Insert
    suspend fun insert(model: T)

    @Update
    suspend fun update(model: T)

    @Query("DELETE FROM TaskModel WHERE id = :id")
    suspend fun delete(id: Int?)
}
package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ir.androidir.todoapp.data.local.database.model.TaskModel

@Dao
interface TaskDao : BaseDao<TaskModel> {
    @Query("SELECT * FROM TaskModel")
    suspend fun selectAll(): List<TaskModel>

    @Query("SELECT * FROM TaskModel WHERE id = :id")
    suspend fun selectItem(id: Int): TaskModel

    @Query("UPDATE TaskModel SET isMarked = :value WHERE id = :id ")
    suspend fun markTask(id: Int, value: Boolean)

    @Query("UPDATE TaskModel SET isDone = :value WHERE id = :id ")
    suspend fun checkTask(id: Int, value: Boolean)

    @Query("DELETE FROM TaskModel WHERE id is :id")
    suspend fun delete(id: Int)
}

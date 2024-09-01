package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Query
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import kotlinx.coroutines.flow.Flow

interface TaskDao :BaseDao<TaskModel> {
    @Query("SELECT * FROM TaskModel")
    suspend fun selectAll(): Flow<List<TaskModel>>

    @Query("SELECT * FROM TaskModel WHERE id = :id")
    suspend fun selectItem(id: Int?): Flow<TaskModel>
}
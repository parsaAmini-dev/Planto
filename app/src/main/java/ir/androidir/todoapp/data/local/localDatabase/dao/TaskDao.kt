package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Dao
import androidx.room.Query
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao :BaseDao<TaskModel> {
    @Query("SELECT * FROM TaskModel")
    fun selectAll(): Flow<List<TaskModel>>

    @Query("SELECT * FROM TaskModel WHERE id = :id")
    fun selectItem(id: Int?): Flow<TaskModel>
}
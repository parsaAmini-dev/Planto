package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Query
import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import kotlinx.coroutines.flow.Flow

interface NoteDao :BaseDao<NoteModel> {
    @Query("SELECT * FROM NoteModel")
    suspend fun selectAll(): Flow<List<NoteModel>>

    @Query("SELECT * FROM NoteModel WHERE id = :id")
    suspend fun selectItem(id: Int?): Flow<NoteModel>
}
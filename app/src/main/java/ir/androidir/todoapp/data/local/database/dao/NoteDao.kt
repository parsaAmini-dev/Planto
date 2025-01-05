package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Query
import ir.androidir.todoapp.data.local.database.model.NoteModel
import kotlinx.coroutines.flow.Flow

@Dao
interface NoteDao : BaseDao<NoteModel> {
    @Query("SELECT * FROM NoteModel")
    fun selectAll(): List<NoteModel>

    @Query("SELECT * FROM NoteModel WHERE id = :id")
    fun selectItem(id: Int): NoteModel

    @Query("DELETE FROM NOTEMODEL WHERE id is :id")
    suspend fun delete(id: Int)
}
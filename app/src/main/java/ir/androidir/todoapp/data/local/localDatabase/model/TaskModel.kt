package ir.androidir.todoapp.data.local.localDatabase.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import java.util.Date

@Entity(foreignKeys = [ForeignKey(
    entity = NoteModel::class,
    parentColumns = arrayOf("id"),
    childColumns = arrayOf("noteId"),
    onDelete = ForeignKey.SET_NULL
)])
data class TaskModel (
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val title: String,
    val body: String,
    val date: Date? = null,
    val alarm: Date? = null,
    val noteId: Int? = null
)

package ir.androidir.todoapp.data.local.localDatabase.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(foreignKeys = [ForeignKey(
    entity = TaskModel::class,
    parentColumns = arrayOf("id"),
    childColumns = arrayOf("taskIds"),
    onDelete = ForeignKey.SET_NULL
)])
data class CategoryModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    val name: String,
    val picId: Int,
    val picColor: Int,
    val tasksCount: Long,
    val taskIds: List<Int>
)

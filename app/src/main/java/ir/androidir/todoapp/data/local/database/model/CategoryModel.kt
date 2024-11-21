package ir.androidir.todoapp.data.local.database.model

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
    val name: String = "",
    val picId: Int = 0,
    val picColor: Int = 0,
    val tasksCount: Long = 0,
    val taskIds: List<Int>? = null
)

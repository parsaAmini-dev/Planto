package ir.androidir.todoapp.data.local.database.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity
data class CategoryModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    var name: String = "",
    var picColor: Int = 0,
    var tasksCount: Long = 0,
    var taskIds: ArrayList<Int> = arrayListOf()
)

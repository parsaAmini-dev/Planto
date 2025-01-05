package ir.androidir.todoapp.data.local.database.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.now
import kotlinx.parcelize.Parcelize

@Entity
@Parcelize
data class TaskModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int? = null,
    var isDone: Boolean = false,
    var title: String = "",
    var categoryId: Int = -1,
    var categoryName: String? = null,
    var date: SimpleDate = now,
    var alarm: Pair<Int, Int> = Pair(-1, -1),
    var noteId: Int = -1,
    var isMarked: Boolean = false
) :Parcelable {
    fun isAlarmNull() = alarm.first.or(alarm.second) < 0
}

package ir.androidir.todoapp.data.local.database.converter

import androidx.room.TypeConverter
import ir.androidir.todoapp.utils.ext.toArrayList

class TaskIdsConverter {
    @TypeConverter
    fun fromString(value: String?): ArrayList<Int> =
        if (value?.isNotEmpty() == true) value.split(",").map { it.toInt() }.toArrayList()
        else arrayListOf()

    @TypeConverter
    fun toString(list: ArrayList<Int>): String = if (list.isNotEmpty()) list.joinToString(",")
    else ""
}

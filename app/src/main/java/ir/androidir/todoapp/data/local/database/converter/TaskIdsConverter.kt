package ir.androidir.todoapp.data.local.database.converter

import androidx.room.TypeConverter

class TaskIdsConverter {
    @TypeConverter
    fun fromString(value: String?): List<Int>? =
        value?.split(",")?.map { it.toInt() }

    @TypeConverter
    fun toString(list: List<Int>?): String? =
        list?.joinToString(",")
}

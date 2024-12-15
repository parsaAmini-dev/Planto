package ir.androidir.todoapp.data.local.database.converter

import androidx.room.TypeConverter

class PairConverter {
    @TypeConverter
    fun fromPair(pair: Pair<Int, Int>): String = "${pair.first},${pair.second}"

    @TypeConverter
    fun toPair(value: String): Pair<Int, Int> =
        Pair(value.split(",")[0].toInt(), value.split(",")[1].toInt())
}
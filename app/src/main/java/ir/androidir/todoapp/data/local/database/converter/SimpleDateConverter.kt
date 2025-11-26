package ir.androidir.todoapp.data.local.database.converter

import androidx.room.TypeConverter
import ir.androidir.todoapp.utils.ext.toDaysList
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class SimpleDateConverter {

    @TypeConverter
    fun fromSimpleDate(date: SimpleDate?): String =
        "${date?.day}/${date?.month}/${date?.year}/${date?.min}/${date?.hour}/${date?.onRepeat}/${date?.repetitionRule}"

    @TypeConverter
    fun toSimpleDate(value: String?): SimpleDate = SimpleDate(
        value!!.split("/")[0].toInt(),
        value.split("/")[1].toInt(),
        value.split("/")[2].toInt(),
        value.split("/")[3].toInt(),
        value.split("/")[4].toInt(),
        value.split("/")[5].toBoolean(),
        value.split("/")[6].toDaysList()
    )
}


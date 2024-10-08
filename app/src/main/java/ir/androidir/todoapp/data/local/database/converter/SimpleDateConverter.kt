package ir.androidir.todoapp.data.local.database.converter

import androidx.room.TypeConverter
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class SimpleDateConverter {

    @TypeConverter
    fun fromSimpleDate(date: SimpleDate?): String = "${date?.year}/${date?.month}/${date?.day}"

    @TypeConverter
    fun toSimpleDate(value: String?): SimpleDate = SimpleDate(
        value!!.split("/")[2].toInt(),
        value.split("/")[1].toInt(),
        value.split("/")[0].toInt()
    )
}


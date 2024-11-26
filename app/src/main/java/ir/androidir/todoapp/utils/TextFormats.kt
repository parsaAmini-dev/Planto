package ir.androidir.todoapp.utils

import ir.androidir.todoapp.utils.simpleDate.SimpleDate

object TextFormats {
    fun alarmFormat(min: Int, hour: Int): String = "${hour}:${min}"
    fun alarmFormat(date: SimpleDate): String = "${date.hour}:${date.min}"
    fun alarmFormat(millisecond: Long): String =
        alarmFormat(SimpleDate.fromMillisecond(millisecond))
}
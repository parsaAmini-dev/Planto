package ir.androidir.todoapp.utils.calendar

import ir.androidir.todoapp.R
import ir.androidir.todoapp.utils.calendar.Days.Friday
import ir.androidir.todoapp.utils.calendar.Days.Monday
import ir.androidir.todoapp.utils.calendar.Days.Saturday
import ir.androidir.todoapp.utils.calendar.Days.Sunday
import ir.androidir.todoapp.utils.calendar.Days.Thursday
import ir.androidir.todoapp.utils.calendar.Days.Tuesday
import ir.androidir.todoapp.utils.calendar.Days.Wednesday

fun Days.toInt(): Int = this.ordinal + 1
fun Int.toDays(): Days = Days.entries[this - 1]

operator fun Days.plus(value: Days): Days {
    val result = this.toInt() + value.toInt()
    while (result > 7) {
        result - 7
    }
    return result.toDays()
}

fun Days.toDaysView(): Int = when (this) {
    Saturday -> R.id.btnSaturday
    Sunday -> R.id.btnSunday
    Monday -> R.id.btnMonday
    Tuesday -> R.id.btnTuesday
    Wednesday -> R.id.btnWednesday
    Thursday -> R.id.btnThursday
    Friday -> R.id.btnFriday
}
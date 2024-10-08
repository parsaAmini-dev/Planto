package ir.androidir.todoapp.utils.simpleDate

import ir.androidir.todoapp.utils.PersianDateConvertor
import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.domain.enums.TaskTime.Future
import ir.androidir.todoapp.domain.enums.TaskTime.Past
import ir.androidir.todoapp.domain.enums.TaskTime.Present
import java.util.Calendar

val now = Calendar.getInstance().let {
    SimpleDate(
        it.get(Calendar.DAY_OF_MONTH),
        (it.get(Calendar.MONTH) + 1),
        it.get(Calendar.YEAR)
    ).toJalali()
}

fun SimpleDate.toJalali() :SimpleDate {
    val date = PersianDateConvertor.gregorianToJalali(this.year,this.month,this.day)
    return SimpleDate(date[0],date[1],date[2])
}

fun SimpleDate.isBefore(other: SimpleDate): Boolean {
    if (this.year < other.year) return true
    if (this.month < other.month) return true
    if (this.day < other.day) return true
    return false
}

fun SimpleDate.isAfter(other: SimpleDate): Boolean {
    if (this.year > other.year) return true
    if (this.month > other.month) return true
    if (this.day > other.day) return true
    return false
}

fun SimpleDate.toDateString(): String = "${this.year}/${this.month}/${this.day}"

fun SimpleDate.isDateRight(date: TaskTime): Boolean = when (date) {
    Present -> this == now
    Past -> this.isBefore(now)
    Future -> this.isAfter(now)
}

fun SimpleDate.toTaskTime(): TaskTime = when {
    this == now -> Present
    this.isBefore(now) -> Past
    else -> Future
}

package ir.androidir.todoapp.utils.simpleDate

import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.domain.enums.TaskTime.Future
import ir.androidir.todoapp.domain.enums.TaskTime.Past
import ir.androidir.todoapp.domain.enums.TaskTime.Present
import ir.androidir.todoapp.utils.PersianDateConvertor
import java.util.Calendar

internal val now: SimpleDate
    get() = Calendar.getInstance().let {
    SimpleDate(
        it.get(Calendar.DAY_OF_MONTH),
        (it.get(Calendar.MONTH) + 1),
        it.get(Calendar.YEAR),
        it.get(Calendar.MINUTE),
        it.get(Calendar.HOUR_OF_DAY),
    ).toJalali()
}

fun SimpleDate.toJalali() :SimpleDate {
    val date = PersianDateConvertor.gregorianToJalali(this.year,this.month,this.day)
    return SimpleDate(date[0], date[1], date[2], this.min, this.hour)
}

fun SimpleDate.toGeorgian(): SimpleDate {
    val date = PersianDateConvertor.jalaliToGregorian(this.year, this.month, this.day)
    return SimpleDate(
        year = date[0],
        month = date[1],
        day = date[2],
        min = this.min,
        hour = this.hour
    )
}

fun SimpleDate.isBefore(other: SimpleDate): Boolean {
    if (this.isDateNone()) return false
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


/**Tasks without specific date are count as future tasks **/
fun SimpleDate.isDateRight(date: TaskTime): Boolean = when (date) {
    Present -> this.isNow(true)
    Past -> this.isBefore(now)
    Future -> this.isAfter(now) || this.isDateNone()
}

fun SimpleDate.toTaskTime(): TaskTime = when {
    this == now -> Present
    this.isBefore(now) -> Past
    else -> Future
}

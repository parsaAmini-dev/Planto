package ir.androidir.todoapp.utils.simpleDate

import ir.androidir.todoapp.domain.enums.TaskLayouts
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

fun SimpleDate.isBefore(other: SimpleDate): Boolean =
    this.toMillisecond() < other.toMillisecond() && !isDateNone()

fun SimpleDate.isAfter(other: SimpleDate): Boolean =
    this.toMillisecond() > other.toMillisecond() || isDateNone()

fun SimpleDate.toDateString(): String = "${this.year}/${this.month}/${this.day}"


/**Tasks without specific date are count as future tasks **/
fun SimpleDate.isDateRight(date: TaskTime): Boolean = when (date) {
    Present -> this.isNow(true)
    Past -> this.isBefore(now)
    Future -> this.isAfter(now) || this.isDateNone()
}

fun SimpleDate.toTaskLayout(): TaskLayouts = when {
    this == now -> TaskLayouts.Today
    this.isBefore(now) -> TaskLayouts.Past
    else -> TaskLayouts.Future
}

fun SimpleDate.getMonthName() = when (month) {
    1 -> "فروردین"
    2 -> "اردیبهشت"
    3 -> "خرداد"
    4 -> "تیر"
    5 -> "مرداد"
    6 -> "شهریور"
    7 -> "مهر"
    8 -> "آبان"
    9 -> "آذر"
    10 -> "دی"
    11 -> "بهمن"
    12 -> "اسفند"
    else -> ""
}

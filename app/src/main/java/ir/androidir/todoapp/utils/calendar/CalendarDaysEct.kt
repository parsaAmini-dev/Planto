package ir.androidir.todoapp.utils.calendar

import ir.androidir.todoapp.utils.calendar.Days.Friday
import ir.androidir.todoapp.utils.calendar.Days.Monday
import ir.androidir.todoapp.utils.calendar.Days.Saturday
import ir.androidir.todoapp.utils.calendar.Days.Sunday
import ir.androidir.todoapp.utils.calendar.Days.Thursday
import ir.androidir.todoapp.utils.calendar.Days.Tuesday
import ir.androidir.todoapp.utils.calendar.Days.Wednesday
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import net.time4j.calendar.PersianCalendar
import kotlin.math.max

object CalendarDaysEct {
    fun getDayOfWeek(date: SimpleDate): Days {
        val day = PersianCalendar.of(date.year, date.month, date.day)

        return when (val dayOfWeek = day.getDayOfWeek().name) {
            "SATURDAY" -> Saturday
            "SUNDAY" -> Sunday
            "MONDAY" -> Monday
            "TUESDAY" -> Tuesday
            "WEDNESDAY" -> Wednesday
            "THURSDAY" -> Thursday
            "FRIDAY" -> Friday
            else -> throw IllegalStateException("Invalid day of week number: $dayOfWeek")
        }
    }

    fun getFirstDayOfMonth(month: Int, year: Int): Days = getDayOfWeek(SimpleDate(1, month, year))

    fun getLastDayOfMonth(month: Int, year: Int, maxDays: Int): Days =
        getDayOfWeek(SimpleDate(maxDays, month, year))
}
package ir.androidir.todoapp.utils.calendar

import ir.androidir.todoapp.utils.calendar.CalendarYearsEct.isLeapYear
import ir.androidir.todoapp.utils.simpleDate.now

object CalendarMonthsEct {
    fun getMaxMonthDays(month: Int = now.month, leapYear: Boolean = isLeapYear()): Int {
        return if (leapYear) {
            if (month <= 6) 31
            else 30
        } else {
            if (month <= 6) 31
            else if (month == 12) 29
            else 30
        }
    }
}
package ir.androidir.todoapp.utils.simpleDate

import android.os.Parcelable
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.constatns.DAY_TO_MILLISECONDS
import ir.androidir.todoapp.utils.constatns.HOUR_TO_MILLISECONDS
import ir.androidir.todoapp.utils.constatns.MINUTE_TO_MILLISECONDS
import ir.androidir.todoapp.utils.constatns.MONTH_TO_MILLISECONDS
import ir.androidir.todoapp.utils.constatns.YEAR_TO_MILLISECONDS
import kotlinx.parcelize.Parcelize
import java.util.Calendar

/**zero for all fields means "without date" **/
@Parcelize
data class SimpleDate(
    var day: Int = 0,
    var month: Int = 0,
    var year: Int = 0,
    var min: Int = 0,
    var hour: Int = 0,
    var onRepeat: Boolean = false,
    var repetitionRule: List<Days> = listOf()
) : Parcelable, Comparable<Any> {

    fun isNow(): Boolean =
        this.year == now.year && this.month == now.month && this.day == now.day

    fun toMillisecond(): Long {
        var time = 0L
        time += (this@SimpleDate.day * DAY_TO_MILLISECONDS)
        time += (this@SimpleDate.month * MONTH_TO_MILLISECONDS)
        time += (this@SimpleDate.year * YEAR_TO_MILLISECONDS)
        time += (this@SimpleDate.hour * HOUR_TO_MILLISECONDS)
        time += (this@SimpleDate.min * MINUTE_TO_MILLISECONDS)
        return time
    }

    fun isDateNone(): Boolean = day == 0 && month == 0 && year == 0

    operator fun minus(value: SimpleDate): SimpleDate =
        SimpleDate(
            this.day - value.day,
            this.month - value.month,
            this.year - value.year,
            this.min - value.min,
            this.hour - value.hour
        )

    operator fun plus(value: SimpleDate): SimpleDate = SimpleDate(
        this.day + value.day,
        this.month + value.month,
        this.year + value.year,
        this.min + value.min,
        this.hour + value.hour,
        this.onRepeat || value.onRepeat,
        this.repetitionRule + value.repetitionRule
    )

    fun isNow(dateOnly: Boolean = false): Boolean {
        return if (!dateOnly) this == now
        else this.day == now.day && this.month == now.month && this.year == now.year
    }

    fun isUnavailable(): Boolean =
        this.year == 0 && this.month == 0 && this.day == 0

    companion object {
        fun fromMillisecond(millisecond: Long): SimpleDate {
            val calendar = Calendar.getInstance().apply { timeInMillis = millisecond }
            return SimpleDate(
                year = calendar.get(Calendar.YEAR),
                month = calendar.get(Calendar.MONTH),
                day = calendar.get(Calendar.DAY_OF_MONTH),
                min = calendar.get(Calendar.MINUTE),
                hour = calendar.get(Calendar.HOUR_OF_DAY)
            )
        }
    }

    override fun compareTo(other: Any): Int =
        when {
            this.isDateNone() -> -2
            this.isAfter(other as SimpleDate) -> 1
            this.isBefore(other) -> -1
            else -> 0
        }

    constructor(repetition: Boolean, rule: List<Days>) : this() {
        onRepeat = repetition
        repetitionRule = rule
    }
}

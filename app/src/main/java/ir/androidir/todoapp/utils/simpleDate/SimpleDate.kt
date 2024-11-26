package ir.androidir.todoapp.utils.simpleDate

import java.util.Calendar


data class SimpleDate(
    val day: Int = 0,
    val month: Int = 0,
    val year: Int = 0,
    val min: Int = 0,
    val hour: Int = 0
) {
    fun isNow(): Boolean =
        this.year == now.year && this.month == now.month && this.day == now.day

    fun toMillisecond(): Long = Calendar.getInstance().apply {
            set(Calendar.DAY_OF_MONTH, this@SimpleDate.day)
            set(Calendar.MONTH, this@SimpleDate.month)
            set(Calendar.YEAR, this@SimpleDate.year)
            set(Calendar.MINUTE, this@SimpleDate.min)
            set(Calendar.HOUR_OF_DAY, this@SimpleDate.hour)
        }.timeInMillis

    companion object {
        fun fromMillisecond(millisecond: Long): SimpleDate {
            val calendar = Calendar.getInstance().apply { timeInMillis = millisecond }
            return SimpleDate(
                min = calendar.get(Calendar.MINUTE),
                hour = calendar.get(Calendar.HOUR_OF_DAY)
            )
        }
    }
}

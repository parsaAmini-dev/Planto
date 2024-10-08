package ir.androidir.todoapp.utils.simpleDate

data class SimpleDate(
    val day: Int,
    val month: Int,
    val year: Int
) {
    fun isNow(): Boolean =
        this.year == now.year && this.month == now.month && this.day == now.day
}

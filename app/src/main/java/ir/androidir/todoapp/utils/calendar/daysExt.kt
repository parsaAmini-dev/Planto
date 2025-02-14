package ir.androidir.todoapp.utils.calendar

fun Days.toInt(): Int = this.ordinal + 1
fun Int.toDays(): Days = Days.entries[this - 1]

operator fun Days.plus(value: Days): Days {
    val result = this.toInt() + value.toInt()
    while (result > 7) {
        result - 7
    }
    return result.toDays()
}
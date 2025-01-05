package ir.androidir.todoapp.utils.ext

import ir.androidir.todoapp.domain.enums.TaskLayouts

fun String.safeSubstring(range: Int) :String =
    if (this.length >= range)
        this.substring(0, range)
    else
        this

fun String.toTaskLayouts() :TaskLayouts = when(this){
    "Today" -> TaskLayouts.Today
    "Past" -> TaskLayouts.Past
    "Future" -> TaskLayouts.Future
    "DoneTasks" -> TaskLayouts.DoneTasks
    else -> throw IllegalStateException("TaskLayouts for this string doesn't exist")
}

/**If the string value is equals to 'check' return 'value', otherwise return 'string' **/
fun String.getIf(check: String, value: String): String = if (this == check) value else this

fun String.ifNotBlank(block: String.() -> Unit) {
    if (this.isNotBlank()) block()
}


package ir.androidir.todoapp.utils.ext

import ir.androidir.todoapp.domain.enums.Language
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.enums.Themes
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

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
    else -> throw IllegalStateException("TaskLayoutsCondition.kt for this string doesn't exist")
}

/**If the string value is equals to 'check' return 'value', otherwise return 'string' **/
fun String.getIf(check: String, value: String): String = if (this == check) value else this

fun String.ifNotBlank(block: String.() -> Unit) {
    if (this.isNotBlank()) block()
}

fun String.toLanguage(): Language = when (this) {
    "en" -> Language.En
    "fa" -> Language.Fa
    else -> throw IllegalStateException("Language for this string doesn't exist")
}

fun String.toTheme(): Themes = when (this) {
    "light" -> Themes.Light
    "dark" -> Themes.Dark
    "default" -> Themes.Default
    else -> throw IllegalStateException("Theme for this string doesn't exist")
}

fun String.toDaysList(): List<Days> {
    return removeSurrounding("[", "]")
        .split(", ")
        .mapNotNull { dayString ->
            try {
                Days.valueOf(dayString)
            } catch (e: IllegalArgumentException) {
                println("Warning: Invalid day name: $dayString")
                null
            }
        }
}
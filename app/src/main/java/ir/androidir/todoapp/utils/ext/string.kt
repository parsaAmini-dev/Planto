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
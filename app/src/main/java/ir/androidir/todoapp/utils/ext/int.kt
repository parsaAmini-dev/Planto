package ir.androidir.todoapp.utils.ext

import ir.androidir.todoapp.domain.enums.TaskLayouts

fun Int.toTaskLayouts() :TaskLayouts = when (this) {
    0 -> TaskLayouts.Today
    1 -> TaskLayouts.Past
    2 -> TaskLayouts.Future
    3 -> TaskLayouts.DoneTasks
    else -> TaskLayouts.Today
}
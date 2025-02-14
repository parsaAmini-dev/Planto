package ir.androidir.todoapp.utils

import android.content.Context
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.enums.TaskLayouts.*

internal val taskHeadersList: (Context, List<TaskLayouts>) -> List<String> = { context, layouts ->
    val mutableList = mutableListOf<String>()
    layouts.forEach {
        when (it) {
            Today -> mutableList.add(context.getString(R.string.today))
            Past -> mutableList.add(context.getString(R.string.previous))
            Future -> mutableList.add(context.getString(R.string.future))
            DoneTasks -> mutableList.add(context.getString(R.string.done_tasks))
        }
    }
    mutableList
}

internal val listColor = arrayListOf(
    R.color.md_theme_primary,
    R.color.blue1,
    R.color.blue2,
    R.color.blue3,
    R.color.blue4,
    R.color.red,
    R.color.purple1,
    R.color.purple2,
    R.color.purple3,
    R.color.md_theme_tertiary,
    R.color.orange1,
    R.color.orange2,
    R.color.yellow1,
    R.color.yellow2,
    R.color.yellowAndGreen,
    R.color.green1,
    R.color.green2,
    R.color.greenAndBlue,
    R.color.md_theme_secondary,
    R.color.white,
    R.color.black
)

internal val WeekDays = listOf(
    "ش",
    "ی",
    "د",
    "س",
    "چ",
    "پ",
    "ج"
)
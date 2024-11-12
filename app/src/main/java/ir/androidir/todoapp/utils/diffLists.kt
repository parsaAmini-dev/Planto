package ir.androidir.todoapp.utils

import android.content.Context
import ir.androidir.todoapp.R
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.enums.TaskLayouts.*

val taskHeadersList: (Context, List<TaskLayouts>) -> List<String> = { context, layouts ->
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
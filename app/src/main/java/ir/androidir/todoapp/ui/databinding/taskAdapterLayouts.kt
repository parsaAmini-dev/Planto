package ir.androidir.todoapp.ui.databinding

import android.content.Context
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.sharedPreferences.getTaskLayouts
import ir.androidir.todoapp.data.local.sharedPreferences.putTasksLayouts
import ir.androidir.todoapp.databinding.TaskHeaderBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.ui.adapter.recyclers.TaskAdapter
import ir.androidir.todoapp.ui.event.TaskHeaderEvent


fun TaskHeaderBinding.setShrinkExpand(
    context: Context,
    tasksLayout: TaskLayouts,
    event: TaskHeaderEvent,
    isShrink: Boolean
) {
    // set preferences value =>
//    val diffValue = getTaskLayouts(context, tasksLayout)
//    if (diffValue) this.expandItem(event, tasksLayout)
//    else this.shrinkItem(event, tasksLayout)


    this.root.setOnClickListener {
        if (isShrink) {
            putTasksLayouts(context,  Pair(tasksLayout, true))
            this.expandItem(event, tasksLayout)
        } else {
            putTasksLayouts(context, Pair(tasksLayout, false))
            this.shrinkItem(event, tasksLayout)
        }
    }
}

fun TaskHeaderBinding.shrinkItem(event: TaskHeaderEvent, tasksLayout: TaskLayouts) {
    event.onHeaderChange(true, tasksLayout)
//    this.flash.setImageResource(R.drawable.ic_flash_up)
}

fun TaskHeaderBinding.expandItem(event: TaskHeaderEvent, tasksLayout: TaskLayouts) {
    event.onHeaderChange(false, tasksLayout)
//    this.flash.setImageResource(R.drawable.ic_flash_down)
}

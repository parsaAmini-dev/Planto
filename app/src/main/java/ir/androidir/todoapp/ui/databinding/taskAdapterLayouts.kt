package ir.androidir.todoapp.ui.databinding

import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.TaskLayoutsCondition
import ir.androidir.todoapp.databinding.TaskHeaderBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.ui.event.TaskHeaderEvent

fun TaskHeaderBinding.shrinkItem(event: TaskHeaderEvent, tasksLayout: TaskLayouts) {
    TaskLayoutsCondition.putTasksLayouts(Pair(tasksLayout, false))
    event.onHeaderChange(true, tasksLayout)
    this.flash.setImageResource(R.drawable.ic_flash_up)
}

fun TaskHeaderBinding.expandItem(event: TaskHeaderEvent, tasksLayout: TaskLayouts) {
    TaskLayoutsCondition.putTasksLayouts(Pair(tasksLayout, true))
    event.onHeaderChange(false, tasksLayout)
    this.flash.setImageResource(R.drawable.ic_flash_down)
}

package ir.androidir.todoapp.ui.event

import ir.androidir.todoapp.domain.enums.TaskLayouts

interface TaskHeaderEvent {
    fun onHeaderChange(shrink: Boolean, adapter: TaskLayouts) {}
}
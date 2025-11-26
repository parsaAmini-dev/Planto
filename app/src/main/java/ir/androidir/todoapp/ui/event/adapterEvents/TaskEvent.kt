package ir.androidir.todoapp.ui.event.adapterEvents

import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.event.BaseRecyclerEvent

interface TaskEvent : BaseRecyclerEvent<UiTask> {
    fun onBookmarkClicked(
        item: UiTask,
        position: Int,
        layout: TaskLayouts
    )

    fun onCheckClicked(
        item: UiTask,
        position: Int,
        from: TaskLayouts,
        to: TaskLayouts = TaskLayouts.DoneTasks
    )
}
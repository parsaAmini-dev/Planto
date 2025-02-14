package ir.androidir.todoapp.ui.event.adapterEvents

import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.event.BaseRecyclerEvent

interface TaskEvent : BaseRecyclerEvent<UiTask> {
    fun onBookmarkClicked(item:UiTask,position: Int)
    fun onCheckClicked(item:UiTask)
}
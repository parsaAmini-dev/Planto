package ir.androidir.todoapp.ui.event.adapterEvents

import ir.androidir.todoapp.domain.model.UiTask

interface TaskEvent : BaseEvent<UiTask> {
    fun onBookmarkClicked(item:UiTask,position: Int)
    fun onCheckClicked(item:UiTask)
}
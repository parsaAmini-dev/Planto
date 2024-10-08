package ir.androidir.todoapp.ui.event.adapterEvents

import ir.androidir.todoapp.domain.model.UiTask

interface TaskEvent : BaseEvent<UiTask> {
    fun onBookmarkClicked(item:UiTask)
    fun onCheckClicked(item:UiTask)
}
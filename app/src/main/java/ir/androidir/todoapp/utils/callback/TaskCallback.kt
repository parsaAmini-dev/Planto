package ir.androidir.todoapp.utils.callback

import ir.androidir.todoapp.domain.model.UiTask

object TaskCallback : DiffCallback<UiTask>() {
    override fun areItemsTheSame(oldItem: UiTask, newItem: UiTask): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: UiTask, newItem: UiTask): Boolean = oldItem == newItem
}
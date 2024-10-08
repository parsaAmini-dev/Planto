package ir.androidir.todoapp.utils.callback

import ir.androidir.todoapp.domain.model.UiCategory

object CategoryDiffCallback : DiffCallback<UiCategory>() {
    override fun areItemsTheSame(oldItem: UiCategory, newItem: UiCategory): Boolean =
        oldItem.id == newItem.id

    override fun areContentsTheSame(oldItem: UiCategory, newItem: UiCategory): Boolean =
        oldItem == newItem
}
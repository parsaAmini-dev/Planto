package ir.androidir.todoapp.ui.event.bshEvents

import ir.androidir.todoapp.domain.model.UiCategory

interface PickCategoryEvent {
    fun onPickCategory(category: UiCategory)
}
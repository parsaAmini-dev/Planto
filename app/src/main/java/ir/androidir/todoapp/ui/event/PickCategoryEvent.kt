package ir.androidir.todoapp.ui.event

import ir.androidir.todoapp.domain.model.UiCategory

interface PickCategoryEvent {
    fun onPickCategory(category: UiCategory)
}
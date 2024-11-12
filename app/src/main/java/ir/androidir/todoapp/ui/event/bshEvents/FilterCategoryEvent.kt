package ir.androidir.todoapp.ui.event.bshEvents

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.domain.model.UiCategory

object FilterCategoryEvent {
    private val _pickCategoryClicked = MutableLiveData<UiCategory?>(null)
    val pickCategoryClicked: LiveData<UiCategory?> get() = _pickCategoryClicked

    fun onPickCategory(category: UiCategory?) = _pickCategoryClicked.postValue(category)
}
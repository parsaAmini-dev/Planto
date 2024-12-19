package ir.androidir.todoapp.ui.databinding

import androidx.lifecycle.LiveData
import androidx.transition.Visibility
import ir.androidir.todoapp.databinding.AdapterTaskLayoutBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.utils.ext.views.isEmpty
import ir.androidir.todoapp.utils.ext.views.isGone

fun TaskRecyclersBinding.setAdapterVisibility() =
    this.root.isGone(this.root.isEmpty())

fun AdapterTaskLayoutBinding.setRecyclerVisibility(
    visibility: Boolean,
) {
    this.root.isGone(!visibility)
}
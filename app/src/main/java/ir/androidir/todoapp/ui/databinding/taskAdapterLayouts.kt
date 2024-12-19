package ir.androidir.todoapp.ui.databinding

import android.content.Context
import androidx.core.view.isGone
import androidx.lifecycle.LiveData
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.sharedPreferences.getTaskLayouts
import ir.androidir.todoapp.data.local.sharedPreferences.putTasksLayouts
import ir.androidir.todoapp.databinding.AdapterTaskLayoutBinding
import ir.androidir.todoapp.databinding.TaskHeaderBinding
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.views.isEmpty
import ir.androidir.todoapp.utils.ext.views.isGone
import kotlinx.coroutines.CoroutineScope

fun AdapterTaskLayoutBinding.updateState(state: RadioState) {
    this.recycler.isGone(this.recycler.isEmpty())
}

fun TaskHeaderBinding.setShrinkExpand(
    context: Context,
    adapter: RecyclerView,
    tasksLayout: TaskLayouts
) {
    // set preferences value =>
    val diffValue = getTaskLayouts(context, tasksLayout)
    if (diffValue) this.expandItem(adapter)
    else this.shrinkItem(adapter)


    this.root.setOnClickListener {
        val isGone = adapter.isGone
        if (isGone) {
            putTasksLayouts(context,  Pair(tasksLayout, true))
            this.expandItem(adapter)
        } else {
            putTasksLayouts(context, Pair(tasksLayout, false))
            this.shrinkItem(adapter)
        }
    }
}

fun TaskHeaderBinding.shrinkItem(adapter: RecyclerView) {
    adapter.isGone(true)
    this.flash.setImageResource(R.drawable.ic_flash_up)
}

fun TaskHeaderBinding.expandItem(adapter: RecyclerView) {
    adapter.isGone(false)
    this.flash.setImageResource(R.drawable.ic_flash_down)
}

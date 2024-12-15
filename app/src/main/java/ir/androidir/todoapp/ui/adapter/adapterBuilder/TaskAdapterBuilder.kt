package ir.androidir.todoapp.ui.adapter.adapterBuilder

import androidx.lifecycle.Lifecycle
import androidx.paging.PagingData
import androidx.paging.filter
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.TaskAdapter
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.simpleDate.isDateRight
import kotlinx.coroutines.CoroutineScope

object TaskAdapterBuilder {
    fun setUpAdapter(
        adapter: TaskAdapter,
        taskLayouts: TaskLayouts,
        data: PagingData<UiTask>,
        scope: CoroutineScope, lifecycle: Lifecycle
    ) {
        scope.launchOnIO {
            val mapData = if (taskLayouts == TaskLayouts.DoneTasks) data
                else data.filter { it.date.isDateRight(taskLayouts.toTaskTime()) }

            adapter.submitData(lifecycle, mapData.filter { it.isDone == taskLayouts.toBoolean() })
        }
    }
}

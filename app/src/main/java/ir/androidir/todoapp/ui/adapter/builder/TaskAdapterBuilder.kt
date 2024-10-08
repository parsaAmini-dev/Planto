package ir.androidir.todoapp.ui.adapter.builder

import androidx.lifecycle.Lifecycle
import androidx.paging.PagingData
import androidx.paging.filter
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.TaskAdapter
import ir.androidir.todoapp.domain.enums.TaskTime
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.simpleDate.isDateRight
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

object TaskAdapterBuilder {
    private lateinit var _adapters: Array<TaskAdapter>

    fun setUpAdapters(
        adapters: Array<TaskAdapter>,
        data: PagingData<UiTask>,
        scope: CoroutineScope, lifecycle: Lifecycle
    ) {
        _adapters = adapters
        for (i in 0..adapters.lastIndex) {
            scope.launchOnIO {
                if (i == 3) {
                    _adapters[i].submitData(lifecycle, data.filter { it.isDone })
                }
                else {
                    val time = TaskTime.getByIndex(i)
                    val list = data.filter { item ->
                        item.date.isDateRight(time)
                    }
                    _adapters[i].submitData(lifecycle, list.filter { !it.isDone })
                }
            }
        }
    }
}
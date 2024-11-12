package ir.androidir.todoapp.ui.adapter.layoutsAdadpter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.paging.PagingData
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.databinding.AdapterTaskLayoutBinding
import ir.androidir.todoapp.databinding.setRecyclerVisibility
import ir.androidir.todoapp.databinding.setShrinkExpand
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.TaskAdapter
import ir.androidir.todoapp.ui.adapter.builder.TaskAdapterBuilder
import ir.androidir.todoapp.ui.event.adapterEvents.TaskEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.toTaskLayouts
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest

/**This adapter shows a list of TaskAdapters and a header for each one **/
class TasksLayoutAdapter(
    private val headers: List<String>,
    private val viewModel: TaskViewModel,
    private val scope: CoroutineScope,
    private val lifecycle: Lifecycle,
    private val taskEvent: TaskEvent,
    private val adaptersSize: Int,
    private val layouts: List<TaskLayouts>
) :
    RecyclerView.Adapter<TasksLayoutAdapter.TasksLayoutViewHolder>() {

    inner class TasksLayoutViewHolder(private val binding: AdapterTaskLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(header: String, taskLayouts: TaskLayouts) {
            // Init header =>
            binding.header.title.text = header
            binding.header.setShrinkExpand(
                binding.root.context,
                binding.recycler,
                taskLayouts
            )

            // Init RecyclerView =>
            val adapter = TaskAdapter(taskEvent)
            binding.recycler.setMyAdapter(adapter)
            submitAdapterData(adapter = adapter, taskLayouts = taskLayouts)
            val allRecyclers = viewModel.visibleRecyclers.value!!
            binding.setRecyclerVisibility(allRecyclers[taskLayouts]!!)
        }

        private fun submitAdapterData(
            data: Flow<PagingData<UiTask>> = viewModel.recyclerItems,
            adapter: TaskAdapter,
            taskLayouts: TaskLayouts
        ) {
            scope.launchOnIO {
                data.collectLatest {
                    TaskAdapterBuilder.setUpAdapter(
                        adapter, taskLayouts, it, scope, lifecycle
                    )
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TasksLayoutViewHolder =
        TasksLayoutViewHolder(
            AdapterTaskLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: TasksLayoutViewHolder, position: Int) =
        holder.bindData(headers[position], layouts[position])

    override fun getItemCount(): Int = adaptersSize
}

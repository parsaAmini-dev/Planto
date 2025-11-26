package ir.androidir.todoapp.ui.base.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.PagingData
import androidx.recyclerview.widget.ConcatAdapter
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.TaskLayoutsCondition.getTaskLayouts
import ir.androidir.todoapp.databinding.IncludeFilterBinding
import ir.androidir.todoapp.databinding.IncludeTaskRadioBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.HeaderAdapter
import ir.androidir.todoapp.ui.adapter.adapterBuilder.TaskAdapterBuilder
import ir.androidir.todoapp.ui.adapter.recyclers.TaskAdapter
import ir.androidir.todoapp.ui.viewManager.TaskRadioManager
import ir.androidir.todoapp.ui.databinding.setUpRadio
import ir.androidir.todoapp.ui.databinding.setUpReviewBoxes
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.TaskHeaderEvent
import ir.androidir.todoapp.ui.event.adapterEvents.TaskEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.ext.isNull
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

/**This class is the base of all classes that show a LIST of tasks.**/
abstract class BaseTasksFragment : Fragment(), TaskEvent, TaskHeaderEvent {
    /**Note: binding in this class is only for task recycler views**/
    private lateinit var recyclersBinding: TaskRecyclersBinding
    val viewModel: TaskViewModel by activityViewModel()
    private val dialogService: IDialogService by inject()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        val views = createView(inflater, container, savedInstanceState)
        recyclersBinding = views.second
        return views.first
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.observeEvents()

        if (viewModel.dateFilter.isNotNull()) {
            viewModel.dateFilter = null
            viewModel.triggerRefresh()
        }

        observeRefreshTrigger()
        clickEvents()
        initAdapters()

        viewCreated(view, savedInstanceState)
    }

    private fun observeRefreshTrigger() = viewModel.refreshTrigger.observeForever {
        if (it) onObserveRefreshTrigger()
    }

    private fun initAdapters() {
        lifecycleScope.launchOnIO {
            viewModel.setRecyclersVisibility()
            launchOnMain {
                viewModel.visibleRecyclers.observe(requireActivity()) {
                    val concatAdapter = ConcatAdapter()
                    recyclersBinding.root.setMyAdapter(concatAdapter)

                    val visibleLayouts = arrayListOf<TaskLayouts>()
                    it.forEach { layout -> if (layout.value) visibleLayouts.add(layout.key) }
                    visibleLayouts.sort()

                    visibleLayouts.forEach { layout ->
                        concatAdapter.addAdapter(
                            HeaderAdapter(
                                layout,
                                event = this@BaseTasksFragment
                            )
                        )

                        val isExpanded = getTaskLayouts(layout)
                        if (isExpanded) {
                            val taskAdapter = TaskAdapter(
                                this@BaseTasksFragment, layout
                            )
                            viewModel.taskAdapters[layout] = taskAdapter

                            concatAdapter.addAdapter(taskAdapter)
                            submitAdapterData(adapter = taskAdapter, taskLayouts = layout)
                        }
                    }


                    onAdaptersInit()
                }

                // Set adapter state after fragment refreshed.
                if (viewModel.needsToRefresh) {
                    viewModel.needsToRefresh = false
                    viewModel.changeAdapterState(RadioState.All)
                }
            }
        }
    }

    private fun submitAdapterData(
        data: Flow<PagingData<UiTask>> = viewModel.recyclerItems,
        adapter: TaskAdapter,
        taskLayouts: TaskLayouts
    ) {
        lifecycleScope.launchOnIO {
            data.collectLatest {
                TaskAdapterBuilder.setUpAdapter(
                    adapter, taskLayouts, it, lifecycleScope, lifecycle
                )
            }
        }
    }

    private fun calculateRecyclersSize(taskLayouts: Map<TaskLayouts, Boolean>): Pair<MutableList<TaskLayouts>, Int> {
        var size = 0
        taskLayouts.forEach { map -> if (map.value) size++ }
        val availableLayouts = mutableListOf<TaskLayouts>().apply {
            taskLayouts.forEach { map -> if (map.value) this.add(map.key) }
        }
        return Pair(availableLayouts, size)
    }

    override fun onBookmarkClicked(
        item: UiTask,
        position: Int,
        layout: TaskLayouts
    ) {
        lifecycleScope.launchOnIO { viewModel.markTask(item) }
        viewModel.taskAdapters[layout]?.refresh()
        bookmarkEvent(item)
    }

    override fun onCheckClicked(item: UiTask, position: Int, from: TaskLayouts, to: TaskLayouts) {
        lifecycleScope.launchOnIO { viewModel.checkTask(item) }
        viewModel.taskAdapters[from]?.refresh()
        viewModel.taskAdapters[to]?.refresh()

        // Adapters' itemCounts don't change right away after refreshing them
        // So we change itemCount manually to prevent conflicts
        if (viewModel.taskAdapters[from]!!.itemCount - 1 < 1 ||
            (viewModel.taskAdapters[to]?.itemCount ?: 1) == 1
        ) initAdapters()

        checkEvent(item)
    }

    override fun onClicked(item: UiTask) = clickOnTaskEvent(item)

    override fun onDelete(id: Int) =
        dialogService.showDeleteDialog(requireContext(), getString(R.string.delete_task)) {
            lifecycleScope.launchOnIO {
                viewModel.deleteItem(id)
                viewModel.triggerRefresh()
            }
        }.also { deleteEvent(id) }

    override fun onHeaderChange(expanded: Boolean, adapter: TaskLayouts) {
        initAdapters()
    }

    /**events for the child classes **/
    open fun viewCreated(view: View, savedInstanceState: Bundle?) {}
    abstract fun createView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding>

    abstract fun clickOnTaskEvent(item: UiTask)

    /**All fragments extending this class must write all of their click events(such as buttons,fab...)in this function**/
    open fun clickEvents() {}
    open fun onObserveRefreshTrigger() {
        initAdapters()
    }

    open fun onAdaptersInit() {}
    open fun bookmarkEvent(item: UiTask) {}
    open fun checkEvent(item: UiTask) {}
    open fun deleteEvent(id: Int?) {}
    open fun initTaskRadio(radio: IncludeTaskRadioBinding, radioManager: TaskRadioManager) {
        radio.setUpRadio(radioManager)

        // Set radioState based on view model to prevent conflicts
        radioManager.onItemChanged(viewModel.radioState)

        setReviewBoxesCount(radio)

        radioManager.onItemChangeListener.observe(requireActivity()) {
            // recyclerItems will be updated
            viewModel.changeAdapterState(it)
        }
    }

    open fun setUpCategoryFilter(
        filterInclude: IncludeFilterBinding,
        radio: IncludeTaskRadioBinding,
        pickCategoryEvent: FilterCategoryEvent
    ) {
        filterInclude.root.setOnClickListener {
            findNavController().navigate(R.id.filterCategoryBottomSheet)
        }

        // Set filter based on viewModel to prevent conflicts
        pickCategoryEvent.onPickCategory(viewModel.categoryFilter)

        pickCategoryEvent.pickCategoryClicked.observe(viewLifecycleOwner) {
            filterInclude.txt.text =
                when {
                    it.isNull() -> getString(R.string.all_tasks)
                    it?.id == 0 -> getString(R.string.no_category)
                    else -> it?.name
                }

            viewModel.categoryFilter = it
            viewModel.triggerRefresh()
            setReviewBoxesCount(radio)
        }
    }

    /**set the number of tasks in each radio state.**/
    open fun setReviewBoxesCount(taskRadioInclude: IncludeTaskRadioBinding) =
        lifecycleScope.launchOnMain {
            taskRadioInclude.setUpReviewBoxes(viewModel.getTaskInfo(), lifecycleScope)
        }
}

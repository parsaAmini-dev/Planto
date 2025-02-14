package ir.androidir.todoapp.ui.base.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.IncludeFilterBinding
import ir.androidir.todoapp.databinding.IncludeTaskRadioBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.layoutsAdadpter.TasksLayoutAdapter
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.databinding.setUpRadio
import ir.androidir.todoapp.ui.databinding.setUpReviewBoxes
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.adapterEvents.TaskEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import ir.androidir.todoapp.utils.taskHeadersList
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

/**This class is the base of all classes THAT show a LIST of tasks.**/
abstract class BaseTasksFragment : Fragment(), TaskEvent {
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

        if (findNavController().previousBackStackEntry?.destination?.id == R.id.calenderFragment) {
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
                    val (availableLayouts, size) = calculateRecyclersSize(it)

                    val adapter = TasksLayoutAdapter(
                        taskHeadersList(recyclersBinding.root.context, availableLayouts),    // view context is safer to user in some cases
                        viewModel,
                        lifecycleScope,
                        lifecycle,
                        this@BaseTasksFragment,
                        size,
                        availableLayouts
                    )


                    recyclersBinding.root.setMyAdapter(adapter)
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

    private fun calculateRecyclersSize(taskLayouts: Map<TaskLayouts, Boolean>): Pair<MutableList<TaskLayouts>, Int> {
        var size = 0
        taskLayouts.forEach { map -> if (map.value) size++ }
        val availableLayouts = mutableListOf<TaskLayouts>().apply {
            taskLayouts.forEach { map -> if (map.value) this.add(map.key) }
        }
        return Pair(availableLayouts, size)
    }

    override fun onBookmarkClicked(item: UiTask, position: Int) {
        lifecycleScope.launchOnIO {
            viewModel.markTask(item)
            viewModel.triggerRefresh()
        }
        bookmarkEvent(item)
    }

    override fun onCheckClicked(item: UiTask) {
        lifecycleScope.launchOnIO {
            viewModel.checkTask(item)
            viewModel.triggerRefresh()
            checkEvent(item)
        }
    }

    override fun onClicked(item: UiTask) = clickOnTaskEvent(item)

    override fun onDelete(id: Int) =
        dialogService.showDeleteDialog(requireContext(), getString(R.string.delete_task)) {
        lifecycleScope.launchOnIO {
            viewModel.deleteItem(id)
            viewModel.triggerRefresh()
        }
    }.also { deleteEvent(id) }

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
            filterInclude.txt.text = it?.name
                ?: if (it?.id == 0) getString(R.string.no_category) else getString(R.string.all_tasks)
            viewModel.categoryFilter = it
            viewModel.triggerRefresh()
            setReviewBoxesCount(radio)
        }
    }

    /**set the number of tasks in each radio state.**/
    open fun setReviewBoxesCount(taskRadioInclude :IncludeTaskRadioBinding) = lifecycleScope.launchOnMain {
        taskRadioInclude.setUpReviewBoxes(viewModel.getTaskInfo(), lifecycleScope)
    }
}

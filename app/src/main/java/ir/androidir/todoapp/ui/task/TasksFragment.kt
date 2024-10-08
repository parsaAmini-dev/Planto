package ir.androidir.todoapp.ui.task

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.paging.LoadState
import androidx.paging.PagingData
import ir.androidir.todoapp.databinding.FragmentTasksBinding
import ir.androidir.todoapp.databinding.setAdapterVisibility
import ir.androidir.todoapp.databinding.setShrinkExpand
import ir.androidir.todoapp.databinding.setUpRadio
import ir.androidir.todoapp.databinding.setUpReviewBoxes
import ir.androidir.todoapp.databinding.updateState
import ir.androidir.todoapp.di.dialogService.IDialogService
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.adapter.TaskAdapter
import ir.androidir.todoapp.ui.adapter.builder.TaskAdapterBuilder
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.event.adapterEvents.TaskEvent
import ir.androidir.todoapp.utils.ext.flowWithStateCreated
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.openAddBsh
import ir.androidir.todoapp.utils.ext.setMyAdapter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collectLatest
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class TasksFragment : Fragment(), TaskEvent {
    private lateinit var binding: FragmentTasksBinding
    private var adapters = arrayOf<TaskAdapter>()
    private val radioManager = TaskRadioManager
    private val viewModel: TaskViewModel by activityViewModel()
    private val adapterBuilder: TaskAdapterBuilder by inject()
    private val dialogService: IDialogService by inject()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        binding = FragmentTasksBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        initAdapters()
        setRecyclersVisibility()
        initTaskRadio()
        observeRefreshTrigger()
        binding.floatingActionButton.setOnClickListener { openAddBsh() }
    }

    private fun observeRefreshTrigger() = viewModel.refreshTrigger.observe(viewLifecycleOwner) {
        submitAdapterData()
    }

    private fun initTaskRadio() {
        binding.taskRadioInclude.setUpRadio(radioManager)

        radioManager.onItemChangeListener.observe(requireActivity()) {
            // recyclerItems will be updated
            changeAdapterState(it)
        }
    }

    /**Done tasks recycler view visibility will be observed and set in the setAdapterVisibility function **/
    private fun setRecyclersVisibility() =
        viewModel.visibleRecyclers.observe(viewLifecycleOwner) {
            binding.include.setAdapterVisibility(it, viewModel.doneVisibility)
        }

    private fun initAdapters() {
        val presentAdapter = TaskAdapter(this)
        val pastAdapter = TaskAdapter(this)
        val futureAdapter = TaskAdapter(this)
        val doneAdapter = TaskAdapter(this)

        adapters = arrayOf(presentAdapter, pastAdapter, futureAdapter, doneAdapter)
        submitAdapterData()



        binding.include.recyclerToday.setMyAdapter(presentAdapter)
        binding.include.recyclerPast.setMyAdapter(pastAdapter)
        binding.include.recyclerFuture.setMyAdapter(futureAdapter)
        binding.include.recyclerDone.setMyAdapter(doneAdapter)
        binding.include.setShrinkExpand(lifecycleScope)
    }

    /**submit the given data to adapters **/
    private fun submitAdapterData(data: Flow<PagingData<UiTask>> = viewModel.recyclerItems) =
        lifecycleScope.launchOnIO {
            data.flowWithStateCreated(lifecycle).collectLatest {
                adapterBuilder.setUpAdapters(
                    adapters,
                    it, lifecycleScope, lifecycle
                )
                setReviewBoxesCount()
            }
        }

    /**set the number of tasks in each radio state**/
    private suspend fun setReviewBoxesCount() =
        binding.taskRadioInclude.setUpReviewBoxes(viewModel.getTaskInfo(), lifecycleScope)

    private fun changeAdapterState(state: RadioState) {
        viewModel.radioState = state
        binding.include.updateState(state)
    }

    override fun onBookmarkClicked(item: UiTask) {
        lifecycleScope.launchOnIO {
            viewModel.markTask(item)
            viewModel.triggerRefresh()
        }
    }

    override fun onCheckClicked(item: UiTask) {
        lifecycleScope.launchOnIO {
            viewModel.checkTask(item)
            viewModel.triggerRefresh()
            launchOnMain { binding.include.updateState(viewModel.radioState) }
        }
    }

    override fun onClicked(item: UiTask) {}

    override fun onDelete(id: Int?) = dialogService.showDeleteDialog(requireContext()) {
        lifecycleScope.launchOnIO {
            viewModel.deleteItem(id)
            viewModel.triggerRefresh()
        }
    }
}

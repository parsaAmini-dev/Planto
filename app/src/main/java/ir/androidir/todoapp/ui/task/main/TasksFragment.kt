package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentTasksBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.BaseTasksFragment
import ir.androidir.todoapp.ui.base.BaseViewBehaviour
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.utils.ext.openAddBsh

class TasksFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentTasksBinding
    private val radioManager = TaskRadioManager
    private val pickCategoryEvent = FilterCategoryEvent

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(true)     //BottomNav should be visible in this fragment

        binding = FragmentTasksBinding.inflate(layoutInflater)
        return Pair(binding.root, binding.include)
    }

    override fun viewCreated(view: View, savedInstanceState: Bundle?) {
        super.viewCreated(view, savedInstanceState)


        initTaskRadio(binding.layoutTop.taskRadioInclude, radioManager)
        setUpCategoryFilter(
            binding.layoutTop.filterInclude,
            binding.layoutTop.taskRadioInclude,
            pickCategoryEvent
        )
        BottomNavEvent.setupEvent(findNavController(), Tasks, viewLifecycleOwner)
    }

    override fun clickEvents() {
        binding.floatingActionButton.setOnClickListener { openAddBsh() }

        binding.layoutTop.txtSeeAll.setOnClickListener {
            viewModel.radioState = RadioState.All
            viewModel.categoryFilter = null
            findNavController().navigate(R.id.action_tasksFragment_to_allTasksFragment)
        }

        binding.layoutTop.categoryInclude.root.setOnClickListener {
            findNavController().navigate(R.id.action_mainFragment_to_categoryFragment)
        }
    }

    override fun onAdaptersInit() {
        setReviewBoxesCount(binding.layoutTop.taskRadioInclude)
    }

    override fun checkEvent(item: UiTask) {
        setReviewBoxesCount(binding.layoutTop.taskRadioInclude)
    }

    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(TasksFragmentDirections.actionTaskFragment(item.id ?: 0))

    override fun onDestroy() {
        super.onDestroy()
    }
}

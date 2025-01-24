package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentAllTasksBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.BaseViewBehaviour
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.utils.ext.openAddBsh
import ir.androidir.todoapp.utils.ext.unit
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setHomeButton

class AllTasksFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentAllTasksBinding
    private val radioManager = TaskRadioManager
    private val pickCategoryEvent = FilterCategoryEvent
    private var fromTasks = true

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(false)     //BottomNav shouldn't be visible in this fragment

        binding = FragmentAllTasksBinding.inflate(layoutInflater)
        return Pair(binding.root, binding.recyclersInclude)
    }

    override fun viewCreated(view: View, savedInstanceState: Bundle?) {
        super.viewCreated(view, savedInstanceState)

        if (findNavController().previousBackStackEntry?.destination?.id != R.id.tasksFragment)
            fromTasks = false


        setUpCategoryFilter(
            binding.includeCategory,
            binding.taskRadioInclude,
            pickCategoryEvent
        )
        initTaskRadio(binding.taskRadioInclude, radioManager)
        setToolbar()


        // If previous backstack fragment is something else than tasksFragment
        // category filtering must be disabled
        if (!fromTasks)
            binding.includeCategory.root.isGone(true)
    }

    override fun clickEvents() {
        binding.fabAdd.setOnClickListener { openAddBsh() }
    }

    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(AllTasksFragmentDirections.taskFragment(item.id))

    private fun setToolbar() {
        if (fromTasks)
            binding.materialToolbar5.title = getString(R.string.all_tasks)

        binding.materialToolbar5.setHomeButton {
            findNavController().popBackStack()
        }
    }

    override fun onAdaptersInit() = setReviewBoxesCount(binding.taskRadioInclude).unit()

    override fun checkEvent(item: UiTask) = setReviewBoxesCount(binding.taskRadioInclude).unit()

    override fun onDestroy() {
        super.onDestroy()
        viewModel.needsToRefresh = true     // Parent fragment needs to be refreshed when back pressed
        viewModel.categoryFilter = null
    }
}
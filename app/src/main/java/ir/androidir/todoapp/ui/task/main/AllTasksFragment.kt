package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.databinding.FragmentAllTasksBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.BaseTasksFragment
import ir.androidir.todoapp.ui.base.BaseViewBehaviour
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.utils.ext.views.setHomeButton

class AllTasksFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentAllTasksBinding
    private val radioManager = TaskRadioManager
    private val pickCategoryEvent = FilterCategoryEvent

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(false)     //BottomNav shouldn't be visible in this fragment

        binding = FragmentAllTasksBinding.inflate(layoutInflater)
        return Pair(binding.root, binding.recyclersInclude)
    }

    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(AllTasksFragmentDirections.taskFragment(item.id ?: 0))

    override fun viewCreated(view: View, savedInstanceState: Bundle?) {
        super.viewCreated(view, savedInstanceState)

        setUpCategoryFilter(binding.includeCategory, binding.taskRadioInclude, pickCategoryEvent)
        initTaskRadio(binding.taskRadioInclude, radioManager)
    }

    override fun clickEvents() {
        binding.materialToolbar5.setHomeButton {
            findNavController().popBackStack()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.needsToRefresh = true     // Parent fragment needs to be refreshed when back pressed
    }
}
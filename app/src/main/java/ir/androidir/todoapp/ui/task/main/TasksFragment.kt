package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.databinding.FragmentTasksBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.NavDrawerEvent
import ir.androidir.todoapp.ui.task.main.view.TasksFragmentView
import ir.androidir.todoapp.utils.ext.unit

class TasksFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentTasksBinding
    private lateinit var _view: TasksFragmentView

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(true)     // BottomNav should be visible in this fragment

        binding = FragmentTasksBinding.inflate(layoutInflater)
        _view = TasksFragmentView(binding,this,this)
        return Pair(binding.root, binding.include)
    }

    override fun viewCreated(view: View, savedInstanceState: Bundle?) {
        super.viewCreated(view, savedInstanceState)
        _view.onViewCreated()
    }

    override fun clickEvents() = _view.setClickEvents()

    override fun onAdaptersInit() = setReviewBoxesCount(binding.layoutTop.taskRadioInclude).unit()

    override fun checkEvent(item: UiTask) = setReviewBoxesCount(binding.layoutTop.taskRadioInclude).unit()

    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(TasksFragmentDirections.actionTaskFragment(item.id))

    override fun onStop() {
        super.onStop()
        NavDrawerEvent.navigationEnabled(false)
    }
}

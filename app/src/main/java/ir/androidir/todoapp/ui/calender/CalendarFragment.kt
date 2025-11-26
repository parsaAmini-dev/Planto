package ir.androidir.todoapp.ui.calender

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.LiveData
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.databinding.FragmentCalendarBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calendar
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.calender.component.CalendarView
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class CalendarFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentCalendarBinding
    private lateinit var _calendar: CalendarView
    private lateinit var selectedDate: LiveData<SimpleDate>

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(true)     // BottomNav should be visible in this fragment

        binding = FragmentCalendarBinding.inflate(layoutInflater)
        return Pair(binding.root, binding.recyclersInclude)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        BottomNavEvent.setupEvent(findNavController(), Calendar, viewLifecycleOwner)

        // Clear filters to show all items
        viewModel.radioState = RadioState.All
        viewModel.categoryFilter = null

        initCalendar()
        onSelectedDateChangeEvent()
    }

    override fun clickEvents() {
        binding.fabAdd.setOnClickListener {
            findNavController().navigate(
                CalendarFragmentDirections.actionCalenderFragmentToAddTaskBottomSheet(
                    selectedDate.value
                )
            )
        }
    }

    private fun initCalendar() {
        _calendar = CalendarView(binding.calendar)
        _calendar.initCalendar()
        selectedDate = _calendar.selectedDate
    }

    private fun onSelectedDateChangeEvent() {
        selectedDate.observe(viewLifecycleOwner) {
            viewModel.dateFilter = it
            viewModel.triggerRefresh()
        }
    }

    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(CalendarFragmentDirections.actionTaskFragment(item.id))
}

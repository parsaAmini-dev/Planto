package ir.androidir.todoapp.ui.viewManager

import ir.androidir.todoapp.databinding.LayoutRepeatingDaysBinding
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.calendar.Days.Friday
import ir.androidir.todoapp.utils.calendar.Days.Monday
import ir.androidir.todoapp.utils.calendar.Days.Saturday
import ir.androidir.todoapp.utils.calendar.Days.Sunday
import ir.androidir.todoapp.utils.calendar.Days.Thursday
import ir.androidir.todoapp.utils.calendar.Days.Tuesday
import ir.androidir.todoapp.utils.calendar.Days.Wednesday
import ir.androidir.todoapp.utils.calendar.toDaysView
import ir.androidir.todoapp.utils.ext.debugLog

internal object RepeatingDaysManager {
    private lateinit var _view: LayoutRepeatingDaysBinding
    private var _activeDays = mutableSetOf<Days>()
    val activeDays: List<Days> get() = _activeDays.toList()

    fun setup(view: LayoutRepeatingDaysBinding, list: List<Days>) {
        _view = view
        _activeDays.addAll(list)


        setDays()
        setDaysEvent()
    }

    private fun setDaysEvent() {
        val changedListener = fun(isChecked: Boolean, day: Days) {
            if (isChecked) _activeDays.add(day) else _activeDays.remove(day)
        }

        _view.btnSaturday.setOnCheckedChangeListener { _, c -> changedListener(c, Saturday) }
        _view.btnSunday.setOnCheckedChangeListener { _, c -> changedListener(c, Sunday) }
        _view.btnMonday.setOnCheckedChangeListener { _, c -> changedListener(c, Monday) }
        _view.btnTuesday.setOnCheckedChangeListener { _, c -> changedListener(c, Tuesday) }
        _view.btnWednesday.setOnCheckedChangeListener { _, c -> changedListener(c, Wednesday) }
        _view.btnThursday.setOnCheckedChangeListener { _, c -> changedListener(c, Thursday) }
        _view.btnFriday.setOnCheckedChangeListener { _, c -> changedListener(c, Friday) }
    }


    private fun setDays() {
        disableAll()
        _activeDays.forEach {
            when (it.toDaysView()) {
                _view.btnSaturday.id -> _view.btnSaturday.isChecked = true
                _view.btnSunday.id -> _view.btnSunday.isChecked = true
                _view.btnMonday.id -> _view.btnMonday.isChecked = true
                _view.btnTuesday.id -> _view.btnTuesday.isChecked = true
                _view.btnWednesday.id -> _view.btnWednesday.isChecked = true
                _view.btnThursday.id -> _view.btnThursday.isChecked = true
                _view.btnFriday.id -> _view.btnFriday.isChecked = true
            }
        }
    }

    private fun disableAll() {
        _view.btnSaturday.isChecked = false
        _view.btnSunday.isChecked = false
        _view.btnMonday.isChecked = false
        _view.btnTuesday.isChecked = false
        _view.btnWednesday.isChecked = false
        _view.btnThursday.isChecked = false
        _view.btnFriday.isChecked = false
    }

    internal fun clearActiveDays() = _activeDays.clear()
}

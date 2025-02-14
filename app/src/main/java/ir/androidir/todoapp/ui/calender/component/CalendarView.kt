package ir.androidir.todoapp.ui.calender.component

import android.annotation.SuppressLint
import android.view.GestureDetector
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.recyclerview.widget.GridLayoutManager
import ir.androidir.todoapp.databinding.CalendarViewBinding
import ir.androidir.todoapp.domain.enums.SwipeGesture
import ir.androidir.todoapp.ui.adapter.recyclers.calendar.MonthDaysAdapter
import ir.androidir.todoapp.ui.adapter.recyclers.calendar.WeekDaysAdapter
import ir.androidir.todoapp.ui.event.adapterEvents.MonthDaysEvent
import ir.androidir.todoapp.ui.runtime.SwipeGestureEvents
import ir.androidir.todoapp.ui.runtime.SwipeGestureListener
import ir.androidir.todoapp.utils.calendar.CalendarDaysEct.getFirstDayOfMonth
import ir.androidir.todoapp.utils.calendar.CalendarDaysEct.getLastDayOfMonth
import ir.androidir.todoapp.utils.calendar.CalendarMonthsEct.getMaxMonthDays
import ir.androidir.todoapp.utils.calendar.CalendarYearsEct
import ir.androidir.todoapp.utils.calendar.toInt
import ir.androidir.todoapp.utils.constatns.MONTH_DAYS_COUNT
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.getMonthName
import ir.androidir.todoapp.utils.simpleDate.now

@SuppressLint("SetTextI18n", "ClickableViewAccessibility")
class CalendarView(private val calendarLayout: CalendarViewBinding) : MonthDaysEvent {
    private val context = calendarLayout.root.context

    private var currentMonth = now.month
    private var currentYear = now.year
    private var currentDay = now.day
    private var selectedDay = currentDay

    private val _selectedDate = MutableLiveData(SimpleDate(selectedDay, currentMonth, currentYear))
    val selectedDate: LiveData<SimpleDate> get() = _selectedDate

    private var isLeapYear = CalendarYearsEct.isLeapYear(currentYear)

    private var maxMonthDays = getMaxMonthDays(currentMonth, isLeapYear)

    private var firstDayOfMonth = getFirstDayOfMonth(currentMonth, currentYear)
    private var lastDayOfMonth = getLastDayOfMonth(currentMonth, currentYear, maxMonthDays)

    private val adaptersLayoutManager: GridLayoutManager
        get() = object : GridLayoutManager(context, 7) {
            override fun canScrollVertically(): Boolean {
                return false
            }
        }

    private val swipeGestureEvent = SwipeGestureEvents.onSwipeGestureEvent
    private lateinit var gestureDetector: GestureDetector


    fun initCalendar() {
        setWeekDaysAdapter()
        setDateFields()
        setChangeDateButtons()
        setSwipeEvents()
    }

    private fun setSwipeEvents() {
        gestureDetector = GestureDetector(context, SwipeGestureListener())

        // Set an OnTouchListener to detect swipes
        calendarLayout.root.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event) // Pass touch events to GestureDetector
            true
        }
        // Recycler view touch event must be set separately
        calendarLayout.recyclerMonthDays.setOnTouchListener { _, event ->
            gestureDetector.onTouchEvent(event)
            true
        }

        swipeGestureEvent.observeForever {
            when (it) {
                SwipeGesture.Right -> changeCurrentDate(SimpleDate(month = -1))

                SwipeGesture.Left -> changeCurrentDate(SimpleDate(month = 1))

                else -> {}
            }

            // Clear Gesture events to prevent conflicts
            if (it != SwipeGesture.None)
                SwipeGestureEvents.swipeGestureEvent(SwipeGesture.None)
        }
    }

    private fun setDateFields() {
        maxMonthDays = getMaxMonthDays(currentMonth, isLeapYear)
        firstDayOfMonth = getFirstDayOfMonth(currentMonth, currentYear)
        lastDayOfMonth = getLastDayOfMonth(currentMonth, currentYear, maxMonthDays)
        isLeapYear = CalendarYearsEct.isLeapYear(currentYear)

        currentDay = if (currentMonth == now.month && currentYear == now.year)
            now.day
        else
            -1

        // Post the current value in order to refresh observers
        _selectedDate.value = SimpleDate(selectedDay, currentMonth, currentYear)


        setMonthAndYear()
        setMonthDaysAdapter()
    }

    private fun setMonthAndYear() = calendarLayout.apply {
        txtMonthAndYear.text = "${SimpleDate(month = currentMonth).getMonthName()} $currentYear"
    }

    private fun setWeekDaysAdapter() {
        val adapter = WeekDaysAdapter()

        calendarLayout.recyclerWeekDays.setMyAdapter(adapter, adaptersLayoutManager)
    }

    private fun setMonthDaysAdapter() {
        val days = createDaysList()
        val adapter = MonthDaysAdapter(days, currentDay, this)
        calendarLayout.recyclerMonthDays.setMyAdapter(adapter, adaptersLayoutManager)
    }

    /** Create a list of all days in a month and add zeros to end and first of the list to show some
     * empty spaces in recycler. **/
    private fun createDaysList(): List<Int> {
        val lst = (1..maxMonthDays).toMutableList()

        val daysBefore =
            firstDayOfMonth.toInt() - 1
        val daysAfter = 7 - lastDayOfMonth.toInt()

        for (i in 1..daysBefore) {
            lst.add(0, 0)
        }

        for (i in 1..daysAfter) {
            lst.add(0)
        }

        while (lst.size < MONTH_DAYS_COUNT) {
            lst.add(0)
        }

        return lst
    }

    private fun setChangeDateButtons() = calendarLayout.apply {
        btnAfter.setOnClickListener { changeCurrentDate(SimpleDate(month = 1)) }
        btnBefore.setOnClickListener { changeCurrentDate(SimpleDate(month = -1)) }
    }

    /** If values are positive date will increase and if they are negative date will decrease **/
    private fun changeCurrentDate(value: SimpleDate) {
        currentMonth += value.month
        currentYear += value.year

        while (currentMonth < 1) {
            currentYear -= 1
            currentMonth += 12
        }

        while (currentMonth > 12) {
            currentYear += 1
            currentMonth -= 12
        }

        setDateFields()
    }


    override fun onClicked(item: SimpleDate) {
        selectedDay = item.day
        _selectedDate.postValue(item + SimpleDate(month = currentMonth, year = currentYear))
    }
}

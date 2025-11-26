package ir.androidir.todoapp.data

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.domain.model.TaskRepetition
import ir.androidir.todoapp.utils.calendar.CalendarDaysEct
import ir.androidir.todoapp.utils.calendar.Days
import ir.androidir.todoapp.utils.calendar.toInt
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.isNotNull
import ir.androidir.todoapp.utils.simpleDate.SimpleDate
import ir.androidir.todoapp.utils.simpleDate.isAfter
import ir.androidir.todoapp.utils.simpleDate.isBefore
import ir.androidir.todoapp.utils.simpleDate.now

class TaskRepetitionServiceImpl(private val taskRepository: ITaskRepository) :
    TaskRepetitionService {
    private val today = CalendarDaysEct.getDayOfWeek(now)

    override suspend fun adjustTaskRepetition(taskRepetition: TaskRepetition) {
        val baseTask = taskRepository.getItem(taskRepetition.taskId)
        val allTasks = taskRepository.getRawData().filter { !it.date.isBefore(now) }

        var futureTaskAvailable = false
        var todayTaskAvailable = false

        allTasks.forEach {
            if (it.id == taskRepetition.taskId) {
                if (it.date.isNow()) todayTaskAvailable = true
                if (it.date.isAfter(now) && !it.isDone && !it.date.isDateNone())
                    futureTaskAvailable = true
            }
        }

        if (!futureTaskAvailable) {
            taskRepository.add(
                TaskModel(
                    title = baseTask.title,
                    categoryName = baseTask.categoryName,
                    categoryId = baseTask.categoryId,
                    date = findNearestDate(taskRepetition.repetition)
                )
            )
        }

        if (!todayTaskAvailable && isInCycle(now, taskRepetition.repetition)) {
            taskRepository.add(
                TaskModel(
                    title = baseTask.title,
                    categoryName = baseTask.categoryName,
                    categoryId = baseTask.categoryId,
                    date = now + SimpleDate(onRepeat = true, repetitionRule = taskRepetition.repetition)
                )
            )
        }
    }

    private fun isInCycle(date: SimpleDate, taskRepetition: List<Days>): Boolean {
        val day = CalendarDaysEct.getDayOfWeek(date)
        return taskRepetition.contains(day)
    }

    private fun findNearestDate(taskRepetition: List<Days>): SimpleDate {
        val futureDay = taskRepetition.find { it > today }
        return if (futureDay.isNotNull())
            now + SimpleDate(
                futureDay!!.toInt() - today.toInt(),
                onRepeat = true, repetitionRule = taskRepetition
            )
        else
            now + SimpleDate(
                7 - today.toInt() + taskRepetition.first().toInt(),
                onRepeat = true, repetitionRule = taskRepetition
            )
    }
}

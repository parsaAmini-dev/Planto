package ir.androidir.todoapp.data

import ir.androidir.todoapp.domain.enums.TaskLayouts

object TaskLayoutsCondition {
    private val _taskLayouts = mutableMapOf(
        Pair(TaskLayouts.DoneTasks, true),
        Pair(TaskLayouts.Past, true),
        Pair(TaskLayouts.Future, true),
        Pair(TaskLayouts.Today, true)
    )

    fun getTaskLayouts(taskLayouts: TaskLayouts): Boolean = _taskLayouts[taskLayouts] ?: true

    fun putTasksLayouts(
        newValue: Pair<TaskLayouts, Boolean>
    ) = _taskLayouts.put(newValue.first, newValue.second)
}

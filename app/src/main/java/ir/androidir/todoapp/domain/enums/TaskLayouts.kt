package ir.androidir.todoapp.domain.enums

/**All task layouts that is available in the TasksFragment **/
enum class TaskLayouts {
    Today, Past, Future, DoneTasks;

    fun toBoolean(): Boolean = this == DoneTasks
    fun toTaskTime(): TaskTime = when (this) {
        Today -> TaskTime.Present
        Past -> TaskTime.Past
        Future -> TaskTime.Future
        else -> throw IllegalStateException("cannot cast this TaskLayout to TaskTime")
    }

    fun toRecyclerPosition(): Int = when (this) {
        Today -> 0
        Past -> 1
        Future -> 2
        DoneTasks -> 3
    }
}
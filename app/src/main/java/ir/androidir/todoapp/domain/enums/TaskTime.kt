package ir.androidir.todoapp.domain.enums

enum class TaskTime {
    Present, Past, Future;

    companion object {
        fun getByIndex(index: Int): TaskTime = when (index) {
            0 -> Present
            1 -> Past
            2 -> Future
            else -> throw IndexOutOfBoundsException("TaskTime for this index doesn't exist")
        }
    }
}
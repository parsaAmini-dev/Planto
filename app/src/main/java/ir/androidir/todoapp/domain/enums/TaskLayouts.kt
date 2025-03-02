package ir.androidir.todoapp.domain.enums

import android.content.Context
import ir.androidir.todoapp.R

/**All task layouts that is available in the TasksFragment **/
enum class TaskLayouts {
    Today, Future,Past, DoneTasks;

    fun toBoolean(): Boolean = this == DoneTasks
    fun toTaskTime(): TaskTime = when (this) {
        Today -> TaskTime.Present
        Past -> TaskTime.Past
        Future -> TaskTime.Future
        else -> throw IllegalStateException("cannot cast this TaskLayout to TaskTime")
    }
    fun getHeader(locale: Language,context: Context) : String = when(locale){
        Language.En -> this.name
        Language.Fa -> when(this) {
            Today -> context.getString(R.string.today)
            Past -> context.getString(R.string.previous)
            Future -> context.getString(R.string.future)
            DoneTasks -> context.getString(R.string.done_tasks)
        }
    }
}
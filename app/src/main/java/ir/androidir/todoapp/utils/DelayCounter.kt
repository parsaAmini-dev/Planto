package ir.androidir.todoapp.utils

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.simpleDate.toGeorgian
import java.util.Calendar

object DelayCounter {
    fun getDelay(item: TaskModel, time: Pair<Int, Int>): Long {
        val clonedItem = item.copy()
        clonedItem.date.hour = time.first
        clonedItem.date.min = time.second
        clonedItem.date = clonedItem.date.toGeorgian()
        return Calendar.getInstance().apply {
            set(Calendar.YEAR, clonedItem.date.year)
            set(Calendar.MONTH, clonedItem.date.month - 1)
            set(Calendar.DAY_OF_MONTH, clonedItem.date.day)
            set(Calendar.HOUR_OF_DAY, clonedItem.date.hour)
            set(Calendar.MINUTE, clonedItem.date.min)
        }.timeInMillis
    }
}
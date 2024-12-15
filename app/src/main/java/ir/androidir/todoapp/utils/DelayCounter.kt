package ir.androidir.todoapp.utils

import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.utils.simpleDate.now

object DelayCounter {
    fun getDelay(item: TaskModel, time: Pair<Int, Int>): Long {
        item.date.hour = time.first
        item.date.min = time.second
        return (item.date - now).toMillisecond()
    }
}
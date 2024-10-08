package ir.androidir.todoapp.domain.mapper

import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.toTaskLayouts

object TaskLayoutsMapper {
    fun fromDataStore(string: String): MutableMap<TaskLayouts, Boolean> {
        val value = if (string == "") "Today:true,Past:true,Future:true,DoneTasks:true"
        else string

        val map = mutableMapOf<TaskLayouts, Boolean>()
        value.split(',').forEach {
            it.split(':').let { str ->
                map[str[0].toTaskLayouts()] = str[1].toBoolean()
            }
        }
        return map
    }

    fun toDataStore(value: MutableMap<TaskLayouts, Boolean>): String {
        var str = ""
        val keys = value.keys.toList()
        val values = value.values.toList()

        for (i in keys.indices) {
            str += "${keys[i]}:${values[i]},"
        }
        return str.dropLast(1)
    }
}
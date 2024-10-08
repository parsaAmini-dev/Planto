package ir.androidir.todoapp.data.local.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.mapper.TaskLayoutsMapper
import ir.androidir.todoapp.utils.constatns.TASK_LAYOUTS
import ir.androidir.todoapp.utils.constatns.TASK_LAYOUTS_PREFERENCES
import ir.androidir.todoapp.utils.ext.launchOnIO
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = TASK_LAYOUTS)

fun getTaskLayouts(context: Context): Flow<Preferences> = context.dataStore.data

fun putTasksLayouts(context: Context, newValue: MutableMap<TaskLayouts,Boolean>,scope: CoroutineScope) {
    scope.launchOnIO {
        val value = TaskLayoutsMapper.toDataStore(newValue)
        context.dataStore.edit { layouts ->
            layouts[TASK_LAYOUTS_PREFERENCES] = value
        }
    }
}
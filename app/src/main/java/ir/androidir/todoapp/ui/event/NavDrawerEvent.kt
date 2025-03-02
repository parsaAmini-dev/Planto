package ir.androidir.todoapp.ui.event

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData

object NavDrawerEvent {
    private val _drawerEnabled = MutableLiveData(true)
    val drawerEnabled: LiveData<Boolean> get() = _drawerEnabled

    fun navigationEnabled(value: Boolean) = _drawerEnabled.postValue(value)
}
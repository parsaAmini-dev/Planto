package ir.androidir.todoapp.ui.runtime

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import ir.androidir.todoapp.domain.enums.SwipeGesture

object SwipeGestureEvents {
    private val _onSwipeGestureEvent = MutableLiveData<SwipeGesture?>(null)
    internal val onSwipeGestureEvent: LiveData<SwipeGesture?> get() = _onSwipeGestureEvent

    internal fun swipeGestureEvent(value: SwipeGesture) = _onSwipeGestureEvent.postValue(value)
}
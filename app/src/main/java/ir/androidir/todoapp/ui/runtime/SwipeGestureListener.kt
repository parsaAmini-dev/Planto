package ir.androidir.todoapp.ui.runtime

import android.view.GestureDetector
import android.view.MotionEvent
import ir.androidir.todoapp.domain.enums.SwipeGesture
import kotlin.math.abs

private const val SWIPE_THRESHOLD = 100
private const val SWIPE_VELOCITY_THRESHOLD = 100

class SwipeGestureListener : GestureDetector.SimpleOnGestureListener() {
    private val event = SwipeGestureEvents

    override fun onFling(
        e1: MotionEvent?,
        e2: MotionEvent,
        velocityX: Float,
        velocityY: Float
    ): Boolean {
        if (e1 == null) return false

        val diffX = e2.x - e1.x
        val diffY = e2.y - e1.y

        if (abs(diffX) > abs(diffY)) { // Horizontal swipe
            if (abs(diffX) > SWIPE_THRESHOLD && abs(velocityX) > SWIPE_VELOCITY_THRESHOLD) {
                if (diffX > 0) {
                    // Swipe Right
                    event.swipeGestureEvent(SwipeGesture.Right)
                } else {
                    // Swipe Left
                    event.swipeGestureEvent(SwipeGesture.Left)
                }
                return true
            }
        }
        return false
    }
}
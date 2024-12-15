package ir.androidir.todoapp.utils

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.view.View
import com.google.android.material.snackbar.Snackbar
import ir.androidir.todoapp.R

fun showSimpleSnack(
    view: View, txt: String, duration: Int = Snackbar.LENGTH_SHORT, btnTxt: Int = R.string.ok
) {
    val snack = Snackbar.make(view, txt, duration)
    snack.setAction(view.context.getString(btnTxt)) {
        snack.dismiss()
    }
    snack.show()
}

fun startTimer(time:Long,block: () -> Unit) =
    Handler(Looper.getMainLooper()).postDelayed({ block() }, time)

fun availableTxt(value: Boolean,context: Context) =
    if (value) context.getString(R.string.available) else context.getString(R.string.none)

fun random(range: IntRange = 0..Int.MAX_VALUE) = range.random()
package ir.androidir.todoapp.utils.ext.views

import android.view.View

// View =>
fun View.isGone(value: Boolean) =
    (if (value) this.visibility = View.GONE else this.visibility = View.VISIBLE)

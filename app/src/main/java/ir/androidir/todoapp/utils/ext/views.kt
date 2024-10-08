package ir.androidir.todoapp.utils.ext

import android.content.Context
import android.view.View
import android.view.inputmethod.InputMethodManager
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter

// View =>
fun View.isGone(value: Boolean) =
    (if (value) this.visibility = View.GONE else this.visibility = View.VISIBLE)

fun View.setBackgroundColorCompat(color: Int) =
    this.setBackgroundColor(ContextCompat.getColor(this.context, color))

fun View.clearBackground() = this.setBackgroundColorCompat(android.R.color.transparent)


// RecyclerView =>
fun RecyclerView.ViewHolder.getString(string: Int): String = itemView.context.getString(string)

/**turn off recycledViews because it has conflicts with paging **/
fun <T> RecyclerView.setMyAdapter(adapter: T) {
    this.adapter = (adapter as Adapter<*>)
    this.layoutManager = LinearLayoutManager(
        context,
        RecyclerView.VERTICAL,
        false
    )
    this.recycledViewPool.setMaxRecycledViews(0, 0)
}

fun RecyclerView.isEmpty(): Boolean = (this.adapter?.itemCount ?: 0) <= 0


// EditText =>
fun EditText.showKeyboard() {
    this.requestFocus()

    val imm = context?.getSystemService(Context.INPUT_METHOD_SERVICE) as? InputMethodManager
    imm?.showSoftInput(this, InputMethodManager.SHOW_IMPLICIT)
}


// ImageView =>
fun ImageView.setColorCompat(id: Int) =
    this.setColorFilter(ContextCompat.getColor(this.context, id))


// TextView =>
fun TextView.setTextColorCompat(color: Int) =
    this.setTextColor(ContextCompat.getColor(this.context, color))
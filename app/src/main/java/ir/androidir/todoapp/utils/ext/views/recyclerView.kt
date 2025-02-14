package ir.androidir.todoapp.utils.ext.views

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import ir.androidir.todoapp.R

fun RecyclerView.ViewHolder.getString(string: Int): String = itemView.context.getString(string)

fun <T> RecyclerView.setMyAdapter(
    adapter: T, layoutManager: LayoutManager = LinearLayoutManager(
        context,
        RecyclerView.VERTICAL,
        false
    )
) {
    this.adapter = (adapter as Adapter<*>)
    this.layoutManager = layoutManager
}

fun RecyclerView.isEmpty(): Boolean = (this.adapter?.itemCount ?: 0) <= 0

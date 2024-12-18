package ir.androidir.todoapp.utils.ext.views

import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.Adapter

fun RecyclerView.ViewHolder.getString(string: Int): String = itemView.context.getString(string)

/**Recycling views is disabled for some recyclers due to its conflicts with paging **/
fun <T> RecyclerView.setMyAdapter(adapter: T) {
    this.adapter = (adapter as Adapter<*>)
    this.layoutManager = LinearLayoutManager(
        context,
        RecyclerView.VERTICAL,
        false
    )
}

fun RecyclerView.isEmpty(): Boolean = (this.adapter?.itemCount ?: 0) <= 0

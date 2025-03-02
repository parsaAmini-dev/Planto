package ir.androidir.todoapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.data.local.sharedPreferences.getLocaleLanguage
import ir.androidir.todoapp.databinding.TaskHeaderBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.utils.ext.unit

class HeaderAdapter(
    private val taskLayout: TaskLayouts
) :
    RecyclerView.Adapter<HeaderAdapter.HeaderViewHolder>() {
    inner class HeaderViewHolder(private val binding: TaskHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private val context = binding.root.context

        fun bind() = binding.apply {
            title.text = taskLayout.getHeader(getLocaleLanguage(context),context)
//            setShrinkExpand(binding.root.context, taskLayout, event, isShrink)
        }.unit()

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HeaderViewHolder =
        HeaderViewHolder(
            TaskHeaderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )

    override fun onBindViewHolder(holder: HeaderViewHolder, position: Int) =
        holder.bind()

    override fun getItemCount(): Int = 1
}

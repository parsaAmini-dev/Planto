package ir.androidir.todoapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.TaskLayoutsCondition
import ir.androidir.todoapp.data.local.sharedPreferences.getLocaleLanguage
import ir.androidir.todoapp.databinding.TaskHeaderBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.ui.databinding.expandItem
import ir.androidir.todoapp.ui.databinding.shrinkItem
import ir.androidir.todoapp.ui.event.TaskHeaderEvent
import ir.androidir.todoapp.utils.ext.unit

class HeaderAdapter(
    private val taskLayout: TaskLayouts,
    private val event: TaskHeaderEvent
) :
    RecyclerView.Adapter<HeaderAdapter.HeaderViewHolder>() {
    inner class HeaderViewHolder(private val binding: TaskHeaderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        private val context = binding.root.context
        private val isExpanded = TaskLayoutsCondition.getTaskLayouts(taskLayout)

        fun bind() = binding.apply {
            title.text = taskLayout.getHeader(getLocaleLanguage(context), context)
            if (!isExpanded) flash.setImageResource(R.drawable.ic_flash_up)
            root.setOnClickListener {
                if (isExpanded) shrinkItem(event, taskLayout) else expandItem(event, taskLayout)
            }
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

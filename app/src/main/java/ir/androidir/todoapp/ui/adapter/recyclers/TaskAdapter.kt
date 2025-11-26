package ir.androidir.todoapp.ui.adapter.recyclers

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ItemTaskBinding
import ir.androidir.todoapp.domain.enums.TaskLayouts
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.databinding.isMarked
import ir.androidir.todoapp.ui.databinding.isNoteAvailable
import ir.androidir.todoapp.ui.databinding.setCheckedState
import ir.androidir.todoapp.ui.event.adapterEvents.TaskEvent
import ir.androidir.todoapp.utils.callback.TaskCallback
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.views.getString
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setTextColorCompat
import ir.androidir.todoapp.utils.simpleDate.isBefore
import ir.androidir.todoapp.utils.simpleDate.now
import ir.androidir.todoapp.utils.simpleDate.toDateString
import ir.androidir.todoapp.utils.simpleDate.toTaskLayout

class TaskAdapter(
    private val taskEvent: TaskEvent,
    private val thisLayout: TaskLayouts
) : PagingDataAdapter<UiTask, TaskAdapter.TaskViewHolder>(TaskCallback) {

    inner class TaskViewHolder(private val binding: ItemTaskBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(item: UiTask, position: Int) {
            // Remove listener to avoid re-firing check event =>
            binding.checkBoxDone.setOnCheckedChangeListener(null)

            // init views =>
            binding.checkBoxDone.isChecked = item.isDone
            binding.txtName.text = item.title
            binding.txtCategory.text =
                if (item.category.isNullOrBlank() || item.categoryId == 0) getString(R.string.no_category) else item.category
            binding.isNoteAvailable(item.note)
            binding.isMarked(item.isMarked, item.isDone)
            binding.setCheckedState(item.isDone, item.isMarked)
            binding.alarm.visibility =
                if (item.alarm && !item.isDone && !item.date.isBefore(now)) View.VISIBLE else View.GONE
            binding.txtDueDate.text = item.date.toDateString()
            binding.txtDueDate.isGone(item.date.isNow() || item.date.isDateNone())

            // If task time is over(Task is in the past)
            if (item.date.isBefore(now) && !item.isDone) {
                binding.txtDueDate.setTextColorCompat(R.color.md_theme_error)
                binding.alarm.isGone(true)
            }

            setEvents(item, position)
        }

        private fun setEvents(item: UiTask, position: Int) {
            itemView.setOnClickListener { taskEvent.onClicked(item) }
            itemView.setOnLongClickListener {
                taskEvent.onDelete(item.id)
                true
            }
            binding.imgDelete.setOnClickListener { taskEvent.onDelete(item.id) }
            binding.imgBookmark.setOnClickListener {
                item.isMarked = (!item.isMarked)
                binding.isMarked(item.isMarked, item.isDone)

                // item will be updated
                taskEvent.onBookmarkClicked(item, position, thisLayout)
            }
            binding.checkBoxDone.setOnCheckedChangeListener { _, isChecked ->
                item.isDone = isChecked
                binding.setCheckedState(isChecked, item.isMarked)

                val to = if (isChecked) TaskLayouts.DoneTasks else item.date.toTaskLayout()
                taskEvent.onCheckClicked(item, position, thisLayout, to)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder =
        TaskViewHolder(
            ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) =
        holder.bindData(getItem(position)!!, position)
}

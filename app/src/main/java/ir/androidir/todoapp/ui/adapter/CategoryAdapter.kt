package ir.androidir.todoapp.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.paging.PagingDataAdapter
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ItemCategoryBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.utils.callback.CategoryDiffCallback
import ir.androidir.todoapp.utils.ext.views.getString
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setColorCompat

class CategoryAdapter(
    private val event: CategoryEvent,
    private val deleteAvailable: Boolean = true
) : PagingDataAdapter<UiCategory, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback) {

    inner class CategoryViewHolder(private val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(item: UiCategory) {
            binding.txtCategory.text =
                if (item.id != 0) item.name else getString(R.string.no_category)
            binding.imgCategory.setColorCompat(item.picColor)
            binding.itemCount.text = item.tasksCount.toString()

            binding.imgDelete.isGone(item.id == 0 || !deleteAvailable)      // NoCategory cannot be delete

            itemView.setOnClickListener {
                event.onClicked(item)
            }

            val delete = fun() {
                if (item.id != 0 && deleteAvailable)   // NoCategory cannot be delete
                    event.onDelete(item.id)
            }

            itemView.setOnLongClickListener {
                delete()
                true
            }

            binding.imgDelete.setOnClickListener { delete() }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder =
        CategoryViewHolder(
            ItemCategoryBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) =
        holder.bindData(getItem(position)!!)
}
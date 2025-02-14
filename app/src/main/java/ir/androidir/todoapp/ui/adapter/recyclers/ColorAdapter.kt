package ir.androidir.todoapp.ui.adapter.recyclers

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.databinding.ItemColorBinding
import ir.androidir.todoapp.ui.event.adapterEvents.ColorEvent
import ir.androidir.todoapp.utils.listColor

class ColorAdapter(
    private val event: ColorEvent
) : RecyclerView.Adapter<ColorAdapter.ColorViewHolder>() {

    inner class ColorViewHolder(private val binding: ItemColorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(color: Int) {
            binding.root.setCardBackgroundColor(ContextCompat.getColor(binding.root.context, color))
            itemView.setOnClickListener {
                event.onClicked(color)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ColorViewHolder =
        ColorViewHolder(
            ItemColorBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: ColorViewHolder, position: Int) =
        holder.bindData(listColor[position])

    override fun getItemCount(): Int = listColor.size
}
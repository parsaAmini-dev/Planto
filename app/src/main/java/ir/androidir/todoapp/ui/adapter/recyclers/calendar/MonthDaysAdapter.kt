package ir.androidir.todoapp.ui.adapter.recyclers.calendar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ItemCalendarBinding
import ir.androidir.todoapp.ui.event.adapterEvents.MonthDaysEvent
import ir.androidir.todoapp.utils.constatns.MONTH_DAYS_COUNT
import ir.androidir.todoapp.utils.ext.unit
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setTextColorCompat
import ir.androidir.todoapp.utils.simpleDate.SimpleDate

class MonthDaysAdapter(
    private val items: List<Int>,
    private val today: Int,
    private val event: MonthDaysEvent
) :
    RecyclerView.Adapter<MonthDaysAdapter.MonthDaysViewHolder>() {

    private var selectedPosition = RecyclerView.NO_POSITION
    private var previousSelectedPosition = RecyclerView.NO_POSITION

    inner class MonthDaysViewHolder(private val binding: ItemCalendarBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(day: Int, isSelected: Boolean) = binding.apply {
            txtDay.text = day.toString()
            binding.todayShape.isGone(day != today)

            selectedCircle.isGone(!isSelected)
            if (isSelected) txtDay.setTextColorCompat(R.color.md_theme_onPrimary)
            else txtDay.setTextColorCompat(R.color.md_theme_onSurface)

            if (day < 1)
                root.isGone(true)



            itemView.setOnClickListener {
                event.onClicked(SimpleDate(day))



                if (bindingAdapterPosition != RecyclerView.NO_POSITION) handleItemClick(bindingAdapterPosition)
            }
        }.unit()

        private fun handleItemClick(position: Int) {
            previousSelectedPosition = selectedPosition
            selectedPosition = position

            notifyItemChanged(previousSelectedPosition)
            notifyItemChanged(selectedPosition)
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MonthDaysViewHolder {
        val itemView =
            ItemCalendarBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MonthDaysViewHolder(itemView)
    }

    override fun onBindViewHolder(holder: MonthDaysViewHolder, position: Int) {
        holder.bindData(
            items[position],
            position == selectedPosition
        )
    }

    override fun getItemCount(): Int = MONTH_DAYS_COUNT
}

package ir.androidir.todoapp.ui.adapter.recyclers.calendar

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.androidir.todoapp.databinding.ItemCalendarBinding
import ir.androidir.todoapp.utils.WeekDays

class WeekDaysAdapter : RecyclerView.Adapter<WeekDaysAdapter.WeekDaysViewHolder>() {

    inner class WeekDaysViewHolder(private val binding: ItemCalendarBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bindData(day: String) { binding.txtDay.text = day }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WeekDaysViewHolder =
        WeekDaysViewHolder(
            ItemCalendarBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )

    override fun onBindViewHolder(holder: WeekDaysViewHolder, position: Int) =
        holder.bindData(WeekDays[position])

    override fun getItemCount(): Int = 7
}
package ir.androidir.todoapp.ui.category

import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.lifecycle.lifecycleScope
import ir.androidir.todoapp.databinding.DialogPickCategoryBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.adapter.CategoryAdapter
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.ui.event.bshEvents.PickCategoryEvent
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import kotlinx.coroutines.flow.collectLatest

class DialogPickCategory(
    private val viewModel: CategoryViewModel,
    private val event: PickCategoryEvent,
    context: Context
) : AlertDialog(context), CategoryEvent {
    private val binding = DialogPickCategoryBinding.inflate(layoutInflater)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        setContentView(binding.root)


        initAdapter()
    }

    private fun initAdapter() =lifecycleScope.launchOnIO {
        viewModel.recyclerItems.collect {
            val adapter = CategoryAdapter(this@DialogPickCategory)
            launchOnMain { binding.recycler.setMyAdapter(adapter) }
            adapter.submitData(it)
        }
    }

    override fun onClicked(item: UiCategory) {
        event.onPickCategory(item)
        dismiss()
    }
}
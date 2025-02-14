package ir.androidir.todoapp.ui.category.bsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentFilterCategoryBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.adapter.recyclers.CategoryAdapter
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import kotlinx.coroutines.flow.collectLatest
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class FilterCategoryBottomSheet : BottomSheetDialogFragment(), CategoryEvent,
    BaseViewBehaviour.BaseCategoryBehavior {
    private lateinit var binding: FragmentFilterCategoryBinding
    private val viewModel: CategoryViewModel by activityViewModel()
    private val event = FilterCategoryEvent

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentFilterCategoryBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.observeTriggerRefresh()

        // Fetch new data before showing recycler view
        fetchNewData(viewModel)

        refreshEvents()
        initAdapter()
        setItemAll()
    }

    private fun refreshEvents() {
        viewModel.observeTriggerRefresh()

        viewModel.adapterRefresh.observeForever { if (it) initAdapter() }
    }

    private fun initAdapter() {
        val adapter = CategoryAdapter(this, false)
        binding.recycler.setMyAdapter(adapter)
        submitData(adapter)
    }

    private fun submitData(adapter: CategoryAdapter) = lifecycleScope.launchOnIO {
        viewModel.recyclerItems.collectLatest {
            adapter.submitData(it)
        }
    }

    private fun setItemAll() = binding.itemAll.apply {
        txtCategory.text = getString(R.string.all_tasks)
        imgDelete.isGone(true)
        itemCount.isGone(true)
        imgCategory.isGone(true)

        root.setOnClickListener {
            event.onPickCategory(null)
            dismiss()
        }
    }

    override fun onClicked(item: UiCategory) {
        event.onPickCategory(item)
        dismiss()
    }
}
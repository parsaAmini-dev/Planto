package ir.androidir.todoapp.ui.category.bsh

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.lifecycleScope
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import ir.androidir.todoapp.databinding.FragmentFilterCategoryBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.adapter.CategoryAdapter
import ir.androidir.todoapp.ui.base.BaseViewBehaviour
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.utils.ext.launchOnIO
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
    }

    private fun refreshEvents() {
        viewModel.observeTriggerRefresh()

        viewModel.adapterRefresh.observeForever { if (it) initAdapter() }
    }

    private fun initAdapter() {
        val adapter = CategoryAdapter(this)
        binding.root.setMyAdapter(adapter)
        submitData(adapter)
    }

    private fun submitData(adapter: CategoryAdapter) = lifecycleScope.launchOnIO {
        viewModel.recyclerItems.collectLatest {
            adapter.submitData(it)
        }
    }

    override fun onClicked(item: UiCategory) {
        if (item.id != 0) event.onPickCategory(item)
        else event.onPickCategory(null)
        dismiss()
    }
}
package ir.androidir.todoapp.ui.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.localDatasource.CategoryLocalDataSource
import ir.androidir.todoapp.databinding.FragmentCategoryBinding
import ir.androidir.todoapp.di.databaseservice.DatabaseServiceImpl
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.adapter.CategoryAdapter
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setHomeButton
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class CategoryFragment : Fragment(), CategoryEvent {
    private lateinit var binding: FragmentCategoryBinding
    private val viewModel: CategoryViewModel by activityViewModel()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoryBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // BottomNavigation is not available here
        BottomNavEvent.navigationEnabled(false)


        refreshEvents()
        initAdapter()
        setToolbar()
        binding.FabAdd.setOnClickListener { addCategory() }
    }

    private fun refreshEvents() {
        viewModel.observeTriggerRefresh()

        viewModel.adapterRefresh.observeForever { if (it) initAdapter() }
    }

    private fun addCategory() =
        findNavController().navigate(R.id.action_categoryFragment_to_addCategoryFragment)

    private fun setToolbar() =
        binding.materialToolbar2.setHomeButton { findNavController().popBackStack() }

    private fun initAdapter() = lifecycleScope.launchOnIO {
        viewModel.recyclerItems.collect {
            val adapter = CategoryAdapter(this@CategoryFragment)
            launchOnMain { binding.recycler.setMyAdapter(adapter) }
            adapter.submitData(it)
        }
    }

    override fun onClicked(item: UiCategory) {

    }
}
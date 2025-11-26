package ir.androidir.todoapp.ui.category

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentCategoryBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calendar
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Categories
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.adapter.recyclers.CategoryAdapter
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.adapterEvents.CategoryEvent
import ir.androidir.todoapp.ui.event.dialogEvents.CategoryOnClickEvent
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.launchOnMain
import ir.androidir.todoapp.utils.ext.views.setHomeButton
import ir.androidir.todoapp.utils.ext.views.setMyAdapter
import kotlinx.coroutines.flow.collectLatest
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.activityViewModel

class CategoryFragment : Fragment(), CategoryEvent, BaseViewBehaviour.BaseCategoryBehavior {
    private lateinit var binding: FragmentCategoryBinding
    private val categoryViewModel: CategoryViewModel by activityViewModel()
    private val taskViewModel: TaskViewModel by activityViewModel()
    private val dialogService: IDialogService by inject()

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

        // Fetch new data before showing recycler view
        fetchNewData(categoryViewModel)

        BottomNavEvent.setupEvent(findNavController(), Categories, viewLifecycleOwner)

        refreshEvents()
        initAdapter()
        binding.FabAdd.setOnClickListener { addCategory() }
    }

    private fun refreshEvents() {
        categoryViewModel.observeTriggerRefresh()

        categoryViewModel.adapterRefresh.observeForever { if (it) initAdapter() }
    }

    private fun addCategory() =
        findNavController().navigate(R.id.actionAddCategory)

    private fun initAdapter() = lifecycleScope.launchOnIO {
        categoryViewModel.recyclerItems.collectLatest {
            val adapter = CategoryAdapter(this@CategoryFragment)
            launchOnMain { binding.recycler.setMyAdapter(adapter) }
            adapter.submitData(it)
        }
    }

    override fun onClicked(item: UiCategory) {
        val category = item
        if (item.id != 0){
            dialogService.showCategoryOnClickDialog(requireContext(), object : CategoryOnClickEvent {
                override fun onClicked(item: Boolean) {
                    if (item)
                        findNavController().navigate(CategoryFragmentDirections.actionAddCategory(category.id))
                    else {
                        taskViewModel.categoryFilter = category
                        findNavController().navigate(R.id.allTasksFragment)
                    }
                }
            })
        } else {
            taskViewModel.categoryFilter = item.apply { name = getString(R.string.no_category) }
            findNavController().navigate(R.id.allTasksFragment)
        }
    }

    override fun onDelete(id: Int) =
        dialogService.showDeleteDialog(requireContext(), getString(R.string.delete_category)) {
            lifecycleScope.launchOnIO {
                categoryViewModel.deleteCategory(id)
                categoryViewModel.triggerRefresh()
            }
        }
}

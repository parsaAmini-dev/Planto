package ir.androidir.todoapp.ui.task.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import androidx.navigation.fragment.findNavController
import com.google.android.material.navigation.NavigationView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentTasksBinding
import ir.androidir.todoapp.databinding.TaskRecyclersBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.domain.model.UiTask
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.component.TaskRadioManager
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.NavDrawerEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.runtime.AppSettings
import ir.androidir.todoapp.utils.ext.unit
import ir.androidir.todoapp.utils.ext.views.isGone
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class TasksFragment : BaseViewBehaviour.BaseTasksFragment() {
    private lateinit var binding: FragmentTasksBinding
    private val radioManager = TaskRadioManager
    private val pickCategoryEvent = FilterCategoryEvent
    private val dialogService: IDialogService by inject()
    private val c: CategoryViewModel by viewModel()

    override fun createView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): Pair<View, TaskRecyclersBinding> {
        BottomNavEvent.navigationEnabled(true)     // BottomNav should be visible in this fragment

        binding = FragmentTasksBinding.inflate(layoutInflater)
        return Pair(binding.root, binding.include)
    }

    override fun viewCreated(view: View, savedInstanceState: Bundle?) {
        super.viewCreated(view, savedInstanceState)


        initTaskRadio(binding.layoutTop.taskRadioInclude, radioManager)
        setUpCategoryFilter(
            binding.layoutTop.filterInclude,
            binding.layoutTop.taskRadioInclude,
            pickCategoryEvent
        )
        navigationDrawer()
        NavDrawerEvent.navigationEnabled(true)
        setNoTasksViews()

        BottomNavEvent.setupEvent(findNavController(), Tasks, viewLifecycleOwner)
    }

    private fun setNoTasksViews() {
        viewModel.visibleRecyclers.observeForever {
            binding.include.root.isGone(!it.containsValue(true))
            binding.txtNoTasks.isGone(it.containsValue(true))
            binding.imgSpiderWeb.isGone(it.containsValue(true))
        }
    }

    override fun clickEvents() {
        binding.fabAdd.setOnClickListener { findNavController().navigate(R.id.addTaskBottomSheet) }

        binding.layoutTop.txtSeeAll.setOnClickListener {
            viewModel.radioState = RadioState.All
            viewModel.categoryFilter = null
            findNavController().navigate(R.id.action_tasksFragment_to_allTasksFragment)
        }
    }

    override fun onAdaptersInit() = setReviewBoxesCount(binding.layoutTop.taskRadioInclude).unit()

    override fun checkEvent(item: UiTask) = setReviewBoxesCount(binding.layoutTop.taskRadioInclude).unit()


    override fun clickOnTaskEvent(item: UiTask) =
        findNavController().navigate(TasksFragmentDirections.actionTaskFragment(item.id))

    private fun navigationDrawer() {
        val drawerLayout = requireActivity().findViewById<DrawerLayout>(R.id.mainDrawer)
        val navigationDrawer =
            requireActivity().findViewById<NavigationView>(R.id.navigation_drawer)

        val actionBarDrawerToggle = ActionBarDrawerToggle(
            requireActivity(),
            drawerLayout,
            binding.layoutTop.materialToolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )
        actionBarDrawerToggle.syncState()
        drawerLayout.addDrawerListener(actionBarDrawerToggle)

        navigationDrawer.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.language -> dialogService.showLanguageDialog(requireContext()) {
                    AppSettings.setAppLocale(requireContext(), this)
                }

                R.id.theme -> dialogService.showThemeDialog(requireContext()) {
                    AppSettings.setAppTheme(requireContext(), this)
                }

//                R.id.appGuide -> dialogService.showAppGuideDialog(requireContext())
                R.id.aboutCreator -> dialogService.showAboutCreatorDialog(requireContext())
            }
            true
        }


        // NavigationDrawer events
        NavDrawerEvent.drawerEnabled.observeForever {
            if (it)
                drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_UNLOCKED)
            else
                drawerLayout.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED)
        }
    }

    override fun onStop() {
        super.onStop()
        NavDrawerEvent.navigationEnabled(false)
    }
}

package ir.androidir.todoapp.ui.task.main.view

import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.navigation.NavigationView
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.FragmentTasksBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.domain.enums.RadioState
import ir.androidir.todoapp.ui.base.view.BaseViewBehaviour
import ir.androidir.todoapp.ui.viewManager.TaskRadioManager
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.ui.event.NavDrawerEvent
import ir.androidir.todoapp.ui.event.bshEvents.FilterCategoryEvent
import ir.androidir.todoapp.ui.runtime.AppSettings
import ir.androidir.todoapp.utils.ext.views.isGone
import org.koin.android.ext.android.inject

class TasksFragmentView(
    private val binding: FragmentTasksBinding,
    private val base: BaseViewBehaviour.BaseTasksFragment,
    private val fragment: Fragment
) {
    private val radioManager = TaskRadioManager
    private val pickCategoryEvent = FilterCategoryEvent
    private val viewModel = base.viewModel
    private val dialogService: IDialogService by fragment.inject()

    internal fun onViewCreated() {
        base.initTaskRadio(binding.layoutTop.taskRadioInclude, radioManager)
        base.setUpCategoryFilter(
            binding.layoutTop.filterInclude,
            binding.layoutTop.taskRadioInclude,
            pickCategoryEvent
        )

        navigationDrawer()
        NavDrawerEvent.navigationEnabled(true)
        setNoTasksViews()
        setClickEvents()

        BottomNavEvent.setupEvent(fragment.findNavController(), Tasks, fragment.viewLifecycleOwner)
    }

    internal fun setClickEvents() {
        binding.fabAdd.setOnClickListener {
            fragment.findNavController().navigate(R.id.addTaskBottomSheet)
        }

        binding.layoutTop.txtSeeAll.setOnClickListener {
            viewModel.radioState = RadioState.All
            viewModel.categoryFilter = null
            fragment.findNavController().navigate(R.id.action_tasksFragment_to_allTasksFragment)
        }
    }

    internal fun setNoTasksViews() {
        viewModel.visibleRecyclers.observeForever {
            binding.include.root.isGone(!it.containsValue(true))
            binding.includeNoTasks.txtNoTasks.isGone(it.containsValue(true))
            binding.includeNoTasks.imgSpiderWeb.isGone(it.containsValue(true))
        }
    }

    internal fun navigationDrawer() {
        val drawerLayout = fragment.requireActivity().findViewById<DrawerLayout>(R.id.mainDrawer)
        val navigationDrawer =
            fragment.requireActivity().findViewById<NavigationView>(R.id.navigation_drawer)

        val actionBarDrawerToggle = ActionBarDrawerToggle(
            fragment.requireActivity(),
            drawerLayout,
            binding.layoutTop.materialToolbar,
            R.string.open_drawer,
            R.string.close_drawer
        )
        actionBarDrawerToggle.syncState()
        drawerLayout.addDrawerListener(actionBarDrawerToggle)

        navigationDrawer.setNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.language -> dialogService.showLanguageDialog(fragment.requireContext()) {
                    AppSettings.setAppLocale(fragment.requireContext(), this)
                }

                R.id.theme -> dialogService.showThemeDialog(fragment.requireContext()) {
                    AppSettings.setAppTheme(fragment.requireContext(), this)
                }

//                R.id.appGuide -> dialogService.showAppGuideDialog(requireContext())
                R.id.aboutCreator -> dialogService.showAboutCreatorDialog(fragment.requireContext())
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
}
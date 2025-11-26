package ir.androidir.todoapp.ui.runtime

import android.app.NotificationManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ir.androidir.todoapp.R
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calendar
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Categories
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.utils.constatns.ALARM_ID
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.views.isGone
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val bottomNavEvent = BottomNavEvent
    private val categoryViewModel: CategoryViewModel by viewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        AppSettings.setAppLocale(this, restartActivity = false)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        checkArguments()
        manageBottomNavigation()
        checkNoCategory()
    }

    private fun checkNoCategory() = lifecycleScope.launchOnIO {
        try {
            categoryViewModel.getCategory(0).hashCode()
        } catch (_: Exception) {
            categoryViewModel.addCategory(
                CategoryModel(
                    id = 0, name = "", picColor = R.color.md_theme_primary
                )
            )
        }
    }

    /**Cancel the alarm notifications when user opens the app **/
    private fun checkArguments() {
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(ALARM_ID)
    }

    private fun manageBottomNavigation() {
        binding.bottomNavigationView.setOnItemReselectedListener {}
        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> bottomNavEvent.newFragmentLoaded(Tasks)
                R.id.calender -> bottomNavEvent.newFragmentLoaded(Calendar)
                R.id.categories -> bottomNavEvent.newFragmentLoaded(Categories)
            }
            true
        }

        bottomNavEvent.navigationEnabled.observe(this) {
            binding.bottomNavigationView.isGone(!it)
        }
    }

//    override fun onBackPressed() {
//        super.onBackPressed()
//        if (bottomNavEvent.navigationEnabled.value!!)
//            binding.bottomNavigationView.selectedItemId = R.id.home
//    }
}

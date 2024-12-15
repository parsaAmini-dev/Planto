package ir.androidir.todoapp.ui.runtime

import android.app.NotificationManager
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calendar
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Profile
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.domain.worker.service.IWorkerService
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.utils.constatns.ALARM_ID
import ir.androidir.todoapp.utils.constatns.DATE_WORK
import ir.androidir.todoapp.utils.ext.debugLog
import ir.androidir.todoapp.utils.ext.launchOnIO
import ir.androidir.todoapp.utils.ext.views.isGone
import ir.androidir.todoapp.utils.simpleDate.now
import ir.androidir.todoapp.utils.startTimer
import org.koin.android.ext.android.inject

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val bottomNavEvent = BottomNavEvent
    private val workerService: IWorkerService by inject()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        checkArguments()
        manageBottomNavigation()
    }

    /**Cancel the alarm notifications when user opens the app **/
    private fun checkArguments() {
        val notificationManager =
            getSystemService(NOTIFICATION_SERVICE) as NotificationManager
        notificationManager.cancel(ALARM_ID)
    }

    private fun manageBottomNavigation() {
        binding.bottomNavigationView.setOnItemReselectedListener {}
        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> bottomNavEvent.newFragmentLoaded(Tasks)
                R.id.calender -> bottomNavEvent.newFragmentLoaded(Calendar)
                R.id.profile -> bottomNavEvent.newFragmentLoaded(Profile)
            }
            true
        }

        bottomNavEvent.navigationEnabled.observe(this) {
            binding.bottomNavigationView.isGone(!it)
        }
    }
}

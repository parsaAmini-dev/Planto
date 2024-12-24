package ir.androidir.todoapp.ui.runtime

import android.app.NotificationManager
import android.content.ComponentName
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calendar
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.ui.event.BottomNavEvent
import ir.androidir.todoapp.utils.constatns.ALARM_ID
import ir.androidir.todoapp.utils.ext.errorLog
import ir.androidir.todoapp.utils.ext.views.isGone


class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val bottomNavEvent = BottomNavEvent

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
            }
            true
        }

        bottomNavEvent.navigationEnabled.observe(this) {
            binding.bottomNavigationView.isGone(!it)
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        if (bottomNavEvent.navigationEnabled.value!!)
            binding.bottomNavigationView.selectedItemId = R.id.home
    }
}

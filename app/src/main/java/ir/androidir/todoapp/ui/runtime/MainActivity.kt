package ir.androidir.todoapp.ui.runtime

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.domain.enums.BottomNavFragment
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Calender
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Profile
import ir.androidir.todoapp.domain.enums.BottomNavFragment.Tasks
import ir.androidir.todoapp.domain.event.BottomNavEvent

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val bottomNavEvent = BottomNavEvent

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.bottomNavigationView.setOnItemReselectedListener {}
        binding.bottomNavigationView.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.home -> bottomNavEvent.newFragmentLoaded(Tasks)
                R.id.calender -> bottomNavEvent.newFragmentLoaded(Calender)
                R.id.profile -> bottomNavEvent.newFragmentLoaded(Profile)
            }
            true
        }
    }
}

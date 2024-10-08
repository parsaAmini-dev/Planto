package ir.androidir.todoapp.ui.runtime

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import ir.androidir.todoapp.R
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.utils.constatns.LOADING_TIME
import ir.androidir.todoapp.utils.ext.clearBackground
import ir.androidir.todoapp.utils.ext.isGone
import ir.androidir.todoapp.utils.ext.setBackgroundColorCompat
import ir.androidir.todoapp.utils.startTimer
import org.koin.core.time.Timer

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}

package ir.androidir.todoapp.ui.runtime

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.localDatasource.ICategoryLocalDataSource
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.databinding.ActivityMainBinding
import ir.androidir.todoapp.domain.model.UiCategory
import ir.androidir.todoapp.ui.task.TaskViewModel
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}

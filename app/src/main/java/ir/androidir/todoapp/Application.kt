package ir.androidir.todoapp

import android.app.Application
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.main.MainViewModel
import ir.androidir.todoapp.ui.note.NoteViewModel
import ir.androidir.todoapp.ui.suggestions.SuggestionsViewModel
import ir.androidir.todoapp.ui.task.TaskViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

class Application :Application() {
    override fun onCreate() {
        super.onCreate()

        val myModules = module {
            viewModel { MainViewModel() }
            viewModel { CategoryViewModel() }
            viewModel { NoteViewModel() }
            viewModel { SuggestionsViewModel() }
            viewModel { TaskViewModel() }
        }

        startKoin {
            androidContext(this@Application)
            modules(myModules)
        }

    }
}
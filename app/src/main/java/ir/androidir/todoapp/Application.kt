package ir.androidir.todoapp

import android.app.Application
import ir.androidir.todoapp.data.local.database.AppDataBase
import ir.androidir.todoapp.data.local.localDatasource.CategoryLocalDataSource
import ir.androidir.todoapp.data.local.localDatasource.ICategoryLocalDataSource
import ir.androidir.todoapp.data.local.localDatasource.INoteLocalDataSource
import ir.androidir.todoapp.data.local.localDatasource.ITaskLocalDataSource
import ir.androidir.todoapp.data.local.localDatasource.NoteLocalDataSource
import ir.androidir.todoapp.data.local.localDatasource.TaskLocalDataSource
import ir.androidir.todoapp.data.repository.CategoryRepository
import ir.androidir.todoapp.data.repository.ICategoryRepository
import ir.androidir.todoapp.data.repository.INoteRepository
import ir.androidir.todoapp.data.repository.ITaskRepository
import ir.androidir.todoapp.data.repository.NoteRepository
import ir.androidir.todoapp.data.repository.TaskRepository
import ir.androidir.todoapp.di.databaseservice.DatabaseServiceImpl
import ir.androidir.todoapp.di.databaseservice.IDatabaseService
import ir.androidir.todoapp.domain.manager.CategoryManager
import ir.androidir.todoapp.domain.manager.ICategoryManager
import ir.androidir.todoapp.domain.manager.INoteManager
import ir.androidir.todoapp.domain.manager.ITaskManager
import ir.androidir.todoapp.domain.manager.NoteManager
import ir.androidir.todoapp.domain.manager.TaskManager
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.main.MainViewModel
import ir.androidir.todoapp.ui.note.NoteViewModel
import ir.androidir.todoapp.ui.suggestion.SuggestionsViewModel
import ir.androidir.todoapp.ui.task.TaskViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

class Application : Application() {
    override fun onCreate() {
        super.onCreate()

        val myModules = module {
            single { AppDataBase.getDataBase(this@Application) }
            single<IDatabaseService> { DatabaseServiceImpl(get()) }
            single<ICategoryLocalDataSource> { CategoryLocalDataSource(get()) }
            single<INoteLocalDataSource> { NoteLocalDataSource(get()) }
            single<ITaskLocalDataSource> { TaskLocalDataSource(get()) }
            single<ICategoryRepository> { CategoryRepository(get()) }
            single<INoteRepository> { NoteRepository(get()) }
            single<ITaskRepository> { TaskRepository(get()) }
            single<ICategoryManager> { CategoryManager(get()) }
            single<INoteManager> { NoteManager(get()) }
            single<ITaskManager> { TaskManager(get()) }
            viewModel { MainViewModel(get()) }
            viewModel { TaskViewModel(get()) }
            viewModel { CategoryViewModel(get()) }
            viewModel { NoteViewModel(get()) }
            viewModel { SuggestionsViewModel() }
        }

        startKoin {
            androidContext(this@Application)
            modules(myModules)
        }

    }
}
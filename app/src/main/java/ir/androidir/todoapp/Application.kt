package ir.androidir.todoapp

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import ir.androidir.todoapp.background.alarm.AlarmServiceImpl
import ir.androidir.todoapp.background.alarm.IAlarmService
import ir.androidir.todoapp.data.TaskRepetitionService
import ir.androidir.todoapp.data.TaskRepetitionServiceImpl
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
import ir.androidir.todoapp.di.paging.PagingProvider
import ir.androidir.todoapp.domain.intent.IntentManager
import ir.androidir.todoapp.domain.intent.IntentManagerImpl
import ir.androidir.todoapp.domain.notification.ISendNotification
import ir.androidir.todoapp.domain.notification.SendNotificationImpl
import ir.androidir.todoapp.domain.permission.service.IPermissionService
import ir.androidir.todoapp.domain.permission.service.PermissionServiceImpl
import ir.androidir.todoapp.ui.adapter.adapterBuilder.TaskAdapterBuilder
import ir.androidir.todoapp.ui.alarm.IShowTimePickerDialog
import ir.androidir.todoapp.ui.alarm.ShowTimePickerDialogImpl
import ir.androidir.todoapp.ui.category.CategoryViewModel
import ir.androidir.todoapp.ui.viewManager.TaskRadioManager
import ir.androidir.todoapp.ui.dialog.DialogServiceImpl
import ir.androidir.todoapp.ui.dialog.IDialogService
import ir.androidir.todoapp.ui.message.ISnackBarService
import ir.androidir.todoapp.ui.message.SnackBarServiceImpl
import ir.androidir.todoapp.ui.note.NoteViewModel
import ir.androidir.todoapp.ui.runtime.AppSettings
import ir.androidir.todoapp.ui.suggestion.SuggestionsViewModel
import ir.androidir.todoapp.ui.task.TaskViewModel
import ir.androidir.todoapp.utils.constatns.ALARM_CHANEL
import ir.androidir.todoapp.utils.constatns.NOTIFICATION_CHANEL_ID
import net.time4j.android.ApplicationStarter
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.context.startKoin
import org.koin.dsl.module

class Application : Application() {
    override fun onCreate() {
        super.onCreate()
        ApplicationStarter.initialize(this, true)
        setupNotificationManager()
        AppSettings.setAppTheme(this)



        val myModules = module {
            single { AppDataBase.getDataBase(this@Application) }
            single<IDatabaseService> { DatabaseServiceImpl(get()) }
            single<ICategoryLocalDataSource> { CategoryLocalDataSource(get()) }
            single<INoteLocalDataSource> { NoteLocalDataSource(get()) }
            single<ITaskLocalDataSource> { TaskLocalDataSource(get()) }
            single<ICategoryRepository> { CategoryRepository(get()) }
            single<INoteRepository> { NoteRepository(get()) }
            single<ITaskRepository> { TaskRepository(get()) }
            single { TaskRadioManager }
            single { TaskAdapterBuilder }
            single { PagingProvider }
            single<IShowTimePickerDialog> { ShowTimePickerDialogImpl() }
            single<IDialogService> { DialogServiceImpl(get(), get()) }
            single<ISendNotification> { SendNotificationImpl(this@Application) }
            single<IntentManager> { IntentManagerImpl() }
            single<IPermissionService> { PermissionServiceImpl() }
            single<ISnackBarService> { SnackBarServiceImpl() }
            single<IAlarmService> { AlarmServiceImpl() }
            single<TaskRepetitionService> { TaskRepetitionServiceImpl(get()) }
            viewModel { TaskViewModel(get(),get(),get(),get(),get(),get()) }
            viewModel { CategoryViewModel(get(),get(),get()) }
            viewModel { NoteViewModel(get()) }
            viewModel { SuggestionsViewModel() }
        }


        startKoin {
            androidContext(this@Application)
            modules(myModules)
        }

    }

    private fun setupNotificationManager() {
        val channelId = NOTIFICATION_CHANEL_ID
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(channelId, ALARM_CHANEL, importance)
            val notificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
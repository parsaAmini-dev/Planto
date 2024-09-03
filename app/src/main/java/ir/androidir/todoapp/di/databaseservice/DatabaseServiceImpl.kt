package ir.androidir.todoapp.di.databaseservice

import android.content.Context
import ir.androidir.todoapp.data.local.database.AppDataBase

class DatabaseServiceImpl(context: Context) : IDatabaseService {
    private val _dataBase = AppDataBase.getDataBase(context)

    override fun getDatabase(): AppDataBase = _dataBase
    override fun provideNoteDao() = _dataBase.noteDao
    override fun provideTaskDao() = _dataBase.taskDao
    override fun provideCategoryDao() = _dataBase.categoryDao
}
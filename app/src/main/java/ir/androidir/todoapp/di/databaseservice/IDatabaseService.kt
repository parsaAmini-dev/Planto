package ir.androidir.todoapp.di.databaseservice

import ir.androidir.todoapp.data.local.database.AppDataBase
import ir.androidir.todoapp.data.local.database.dao.CategoryDao
import ir.androidir.todoapp.data.local.database.dao.NoteDao
import ir.androidir.todoapp.data.local.database.dao.TaskDao

interface IDatabaseService {
    fun getDatabase(): AppDataBase
    fun provideNoteDao(): NoteDao
    fun provideTaskDao(): TaskDao
    fun provideCategoryDao(): CategoryDao
}
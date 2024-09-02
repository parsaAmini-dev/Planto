package ir.androidir.todoapp.data.local.localDatabase.dao

import ir.androidir.todoapp.data.local.localDatabase.MyDataBase

class DaoProvider(private val dataBase: MyDataBase) {
    fun provideNoteDao() = dataBase.noteDao
    fun provideTaskDao() = dataBase.taskDao
    fun provideCategoryDao() = dataBase.categoryDao
}
package ir.androidir.todoapp.data.local.localDatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ir.androidir.todoapp.data.local.localDatabase.converter.DateConverter
import ir.androidir.todoapp.data.local.localDatabase.converter.TaskIdsConverter
import ir.androidir.todoapp.data.local.localDatabase.dao.CategoryDao
import ir.androidir.todoapp.data.local.localDatabase.dao.NoteDao
import ir.androidir.todoapp.data.local.localDatabase.dao.TaskDao
import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import ir.androidir.todoapp.data.local.localDatabase.model.TaskModel
import ir.androidir.todoapp.utils.DATABASE_NAME

@Database(
    version = 1,
    exportSchema = false,
    entities = [
        NoteModel::class,
        TaskModel::class,
        CategoryModel::class
    ]
)
@TypeConverters(TaskIdsConverter::class,DateConverter::class)
abstract class MyDataBase : RoomDatabase() {

    abstract val noteDao: NoteDao
    abstract val taskDao: TaskDao
    abstract val categoryDao: CategoryDao

    companion object {
        private var mDataBase: MyDataBase? = null

        fun getDataBase(context: Context): MyDataBase? {
            if (mDataBase == null) {
                mDataBase = Room.databaseBuilder(
                    context.applicationContext,
                    MyDataBase::class.java,
                    DATABASE_NAME
                ).build()
            }

            return mDataBase!!
        }

    }

}

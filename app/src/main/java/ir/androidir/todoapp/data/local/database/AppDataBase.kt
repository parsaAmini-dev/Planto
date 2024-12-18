package ir.androidir.todoapp.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import ir.androidir.todoapp.data.local.database.converter.PairConverter
import ir.androidir.todoapp.data.local.database.converter.SimpleDateConverter
import ir.androidir.todoapp.data.local.database.converter.TaskIdsConverter
import ir.androidir.todoapp.data.local.database.dao.CategoryDao
import ir.androidir.todoapp.data.local.database.dao.NoteDao
import ir.androidir.todoapp.data.local.database.dao.TaskDao
import ir.androidir.todoapp.data.local.database.model.CategoryModel
import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.data.local.database.model.TaskModel
import ir.androidir.todoapp.utils.NullDataBaseException
import ir.androidir.todoapp.utils.constatns.DATABASE_NAME

@Database(
    version = 10,
    exportSchema = false,
    entities = [
        NoteModel::class,
        TaskModel::class,
        CategoryModel::class
    ]
)
@TypeConverters(TaskIdsConverter::class,SimpleDateConverter::class,PairConverter::class)
abstract class AppDataBase : RoomDatabase() {

    abstract val noteDao: NoteDao
    abstract val taskDao: TaskDao
    abstract val categoryDao: CategoryDao

    companion object {
        private var mDataBase: AppDataBase? = null

        fun getDataBase(context: Context): AppDataBase {
            if (mDataBase == null) {
                mDataBase = Room.databaseBuilder(
                    context.applicationContext,
                    AppDataBase::class.java,
                    DATABASE_NAME
                ).fallbackToDestructiveMigration().build()
            }

            return mDataBase ?: throw NullDataBaseException
        }

    }

}

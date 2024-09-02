package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Dao
import androidx.room.Query
import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import kotlinx.coroutines.flow.Flow

@Dao
interface CategoryDao : BaseDao<CategoryModel> {
    @Query("SELECT * FROM CategoryModel")
    fun selectAll(): Flow<List<CategoryModel>>

    @Query("SELECT * FROM CategoryModel WHERE id = :id")
    fun selectItem(id: Int?): Flow<CategoryModel>
}
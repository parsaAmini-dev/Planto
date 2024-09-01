package ir.androidir.todoapp.data.local.localDatabase.dao

import androidx.room.Query
import ir.androidir.todoapp.data.local.localDatabase.model.CategoryModel
import kotlinx.coroutines.flow.Flow

interface CategoryDao :BaseDao<CategoryModel> {
    @Query("SELECT * FROM CategoryModel")
    suspend fun selectAll(): Flow<List<CategoryModel>>

    @Query("SELECT * FROM CategoryModel WHERE id = :id")
    suspend fun selectItem(id: Int?): Flow<CategoryModel>
}
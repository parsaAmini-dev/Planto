package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Query
import ir.androidir.todoapp.data.local.database.model.CategoryModel

@Dao
interface CategoryDao : BaseDao<CategoryModel> {
    @Query("SELECT * FROM CategoryModel")
    fun selectAll(): List<CategoryModel>

    @Query("SELECT * FROM CategoryModel ORDER BY id LIMIT :limit OFFSET :offset")
    suspend fun selectAllPaging(limit: Int, offset: Int): List<CategoryModel>

    @Query("SELECT * FROM CategoryModel WHERE id = :id")
    suspend fun selectItem(id: Int?): CategoryModel
}
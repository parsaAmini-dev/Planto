package ir.androidir.todoapp.data.local.database.dao

import androidx.room.Dao
import androidx.room.Query
import ir.androidir.todoapp.data.local.database.model.CategoryModel

@Dao
interface CategoryDao : BaseDao<CategoryModel> {
    @Query("SELECT * FROM CategoryModel")
    fun selectAll(): List<CategoryModel>

    @Query("SELECT * FROM CategoryModel WHERE id = :id")
    suspend fun selectItem(id: Int): CategoryModel

    @Query("UPDATE CategoryModel SET taskIds=:tasks WHERE id is :categoryId")
    suspend fun updateTasksOfCategory(categoryId: Int, tasks: List<Int>)

    @Query("DELETE FROM CategoryModel WHERE id is :id")
    suspend fun delete(id: Int)
}
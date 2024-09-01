package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import ir.androidir.todoapp.data.local.localDatasource.INoteLocalDataSource
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val dataSource: INoteLocalDataSource) : INoteRepository {
    override suspend fun getAll(): Flow<List<NoteModel>> = dataSource.getAll()
    override suspend fun getItem(id: Int?): Flow<NoteModel> = dataSource.getItem(id)
    override suspend fun add(model: NoteModel) = dataSource.add(model)
    override suspend fun update(model: NoteModel) = dataSource.update(model)
    override suspend fun delete(model: NoteModel) = dataSource.delete(model)
}
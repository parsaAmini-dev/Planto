package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.localDatabase.dao.NoteDao
import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import kotlinx.coroutines.flow.Flow

class NoteLocalDataSource(private val dao: NoteDao) : INoteLocalDataSource {
    override suspend fun getAll(): Flow<List<NoteModel>> = dao.selectAll()
    override suspend fun getItem(id: Int?): Flow<NoteModel> = dao.selectItem(id)
    override suspend fun add(model: NoteModel) = dao.insert(model)
    override suspend fun update(model: NoteModel) = dao.update(model)
    override suspend fun delete(model: NoteModel) = dao.delete(model)
}
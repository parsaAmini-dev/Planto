package ir.androidir.todoapp.data.local.localDatasource

import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.di.databaseservice.IDatabaseService

class NoteLocalDataSource(databaseService: IDatabaseService) : INoteLocalDataSource {
    private val dao = databaseService.provideNoteDao()

    override suspend fun getAll(): List<NoteModel> = dao.selectAll()
    override suspend fun getItem(id: Int?): NoteModel = dao.selectItem(id)
    override suspend fun add(model: NoteModel) = dao.insert(model)
    override suspend fun update(model: NoteModel) = dao.update(model)
    override suspend fun delete(id: Int?) = dao.delete(id)
}
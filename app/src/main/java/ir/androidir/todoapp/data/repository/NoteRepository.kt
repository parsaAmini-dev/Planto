package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.mapper.NoteMapper.toEntity
import ir.androidir.todoapp.data.local.database.mapper.NoteMapper.toUi
import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.data.local.localDatasource.INoteLocalDataSource
import ir.androidir.todoapp.domain.model.UiNote

class NoteRepository(private val dataSource: INoteLocalDataSource) : INoteRepository {
    override suspend fun getAll(): List<UiNote> =
        dataSource.getAll().map { it.toUi() }

    override suspend fun getItem(id: Int?): NoteModel = dataSource.getItem(id)
    override suspend fun add(model: NoteModel) = dataSource.add(model)
    override suspend fun update(model: UiNote) = dataSource.update(model.toEntity(this))
    override suspend fun delete(id: Int?) = dataSource.delete(id)
}
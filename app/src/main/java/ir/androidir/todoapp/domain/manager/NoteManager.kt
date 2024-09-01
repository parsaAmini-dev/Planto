package ir.androidir.todoapp.domain.manager

import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import ir.androidir.todoapp.data.repository.NoteRepository
import kotlinx.coroutines.flow.Flow

class NoteManager(private val noteRepository: NoteRepository) :INoteManager {
    override suspend fun getAll(): Flow<List<NoteModel>> = noteRepository.getAll()
    override suspend fun getItem(id: Int?): Flow<NoteModel> = noteRepository.getItem(id)
    override suspend fun add(model: NoteModel) = noteRepository.add(model)
    override suspend fun update(model: NoteModel) = noteRepository.update(model)
    override suspend fun delete(model: NoteModel) = noteRepository.delete(model)
}
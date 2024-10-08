package ir.androidir.todoapp.data.local.database.mapper

import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.data.repository.NoteRepository
import ir.androidir.todoapp.domain.model.UiNote
import ir.androidir.todoapp.utils.ext.safeSubstring

object NoteMapper {
    fun NoteModel.toUi(): UiNote =
        UiNote(
            this.id ?: -1,
            this.title,
            this.body.safeSubstring(30)
        )

    suspend fun UiNote.toEntity(noteRepository: NoteRepository): NoteModel =
        noteRepository.getItem(this.id)
}
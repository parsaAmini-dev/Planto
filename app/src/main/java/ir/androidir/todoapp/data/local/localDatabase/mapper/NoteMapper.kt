package ir.androidir.todoapp.data.local.localDatabase.mapper

import ir.androidir.todoapp.data.local.localDatabase.model.NoteModel
import ir.androidir.todoapp.data.repository.NoteRepository
import ir.androidir.todoapp.domain.uimodel.UiNote
import ir.androidir.todoapp.domain.uimodel.UiTask
import ir.androidir.todoapp.utils.ext.safeSubstring
import kotlinx.coroutines.flow.lastOrNull

object NoteMapper {
    fun NoteModel.toUi(): UiNote =
        UiNote(
            this.id ?: -1,
            this.title,
            this.body.safeSubstring(30)
        )

    suspend fun UiTask.toEntity(noteRepository: NoteRepository): NoteModel? =
        noteRepository.getItem(this.id).lastOrNull()
}
package ir.androidir.todoapp.data.repository

import ir.androidir.todoapp.data.local.database.model.NoteModel
import ir.androidir.todoapp.domain.model.UiNote

interface INoteRepository :BaseRepository<UiNote,NoteModel>
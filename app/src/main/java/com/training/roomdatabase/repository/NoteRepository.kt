package com.training.roomdatabase.repository

import com.training.roomdatabase.database.Note
import com.training.roomdatabase.database.NoteDataBase

class NoteRepository {

    private val dao = NoteDataBase.getInstanceWithoutContext().getNoteDao()

    fun insertNote(note: Note) {
        dao.insertNote(note)
    }
}
package com.training.roomdatabase.repository

import androidx.lifecycle.LiveData
import com.training.roomdatabase.database.Note
import com.training.roomdatabase.database.NoteDataBase
import io.reactivex.rxjava3.core.Completable

class NoteRepository {

    private val dao = NoteDataBase.getInstanceWithoutContext().getNoteDao()

    fun insertNote(note: Note) :Completable {
        return dao.insertNote(note)
    }

    fun getAllNote() :LiveData<List<Note>> = dao.getAllNotes()
}
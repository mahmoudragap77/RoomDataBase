package com.training.roomdatabase

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.training.roomdatabase.database.Note
import com.training.roomdatabase.database.NoteDataBase
import com.training.roomdatabase.repository.NoteRepository

class NoteViewModel : ViewModel() {

    val newNote = MutableLiveData<String>()

    val repository = NoteRepository()

    fun addNote() {
        newNote.value?.let {
            repository.insertNote(Note(0, true, it, "12/12/2023"))
            newNote.postValue("")
        }
    }


}
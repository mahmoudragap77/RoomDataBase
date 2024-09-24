package com.training.roomdatabase.ui

import android.annotation.SuppressLint
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.training.roomdatabase.database.Note
import com.training.roomdatabase.repository.NoteRepository
import io.reactivex.rxjava3.schedulers.Schedulers

class NoteViewModel : ViewModel() {

     val _newNoteText = MutableLiveData<String>()

    val repository = NoteRepository()
    val notes: LiveData<List<Note>> = repository.getAllNote()




    @SuppressLint("CheckResult")
    fun addNote() {
        _newNoteText.value?.let {
            repository.insertNote(Note(0, true, it, "12/12/2023"))
                .subscribeOn(Schedulers.io())
                .subscribe()
            _newNoteText.postValue("")
        }
    }




}
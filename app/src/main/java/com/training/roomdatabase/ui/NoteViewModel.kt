package com.training.roomdatabase.ui

import android.annotation.SuppressLint
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.training.roomdatabase.database.Note
import com.training.roomdatabase.repository.NoteRepository
import io.reactivex.rxjava3.schedulers.Schedulers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.launch
import java.util.Date

class NoteViewModel : ViewModel() {

     val _newNoteText = MutableLiveData<String>()

    private val repository = NoteRepository()
    val notes= MutableLiveData<List<Note>>()
    val filterNote= MutableStateFlow("")


    init {

        viewModelScope.launch {
        repository.getAllNote().collect{
            notes.postValue(it)
        }
        }

        viewModelScope.launch {
            filterNote.debounce(1000).collect{
                val result =repository.getFilterNote(it)
                notes.postValue(result)
            }
        }
    }
    fun addNote(){
        viewModelScope.launch {
           _newNoteText.value?.let {
               repository.insertNote(Note(0, true, it, Date(),5))
               _newNoteText.postValue("")
           }

        }
    }







}
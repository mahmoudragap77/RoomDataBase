package com.training.roomdatabase.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.core.Observable
import io.reactivex.rxjava3.core.Single


@Dao
interface NoteDao {
    @Insert
    fun insertNote(note: Note) :Completable

    @Delete
    fun deleteNote(note: Note) :Completable

    @Update
    fun updateNote(note: Note) :Completable

    @Query("SELECT * FROM NOTES_TABLE ORDER By id Desc")
    fun getAllNotes(): LiveData<List<Note>>

}
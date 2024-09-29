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
import kotlinx.coroutines.flow.Flow


@Dao
interface NoteDao {
    @Insert
    suspend fun insertNote(note: Note)

    @Delete
    suspend fun deleteNote(note: Note)

    @Update
    suspend fun updateNote(note: Note)

    @Query("SELECT * FROM NOTES_TABLE ORDER By id Desc")
    fun getAllNotes(): Flow<List<Note>>

    @Query("SELECT * FROM NOTES_TABLE WHERE content LIKE :search ORDER By id Desc")
    suspend fun getFilterNote(search : String): List<Note>

}
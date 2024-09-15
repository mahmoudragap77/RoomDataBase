package com.training.roomdatabase.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Note::class], version = 1)
abstract class NoteDataBase : RoomDatabase() {

    abstract fun getNoteDao(): NoteDao

   companion object{
       @Volatile private var instance : NoteDataBase? = null

       fun getInstance(context : Context) : NoteDataBase {
           return instance ?: synchronized(this){ buildDataBase(context).also { instance = it }}
       }

       fun getInstanceWithoutContext() : NoteDataBase {
           return instance!!
       }

     private  fun buildDataBase(context : Context) :NoteDataBase {
           return Room.databaseBuilder(context,NoteDataBase::class.java,"database").build()
       }
   }
}
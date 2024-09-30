package com.training.roomdatabase.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "NOTES_TABLE")
data class Note(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val isImportant: Boolean,
    val content: String,
    val dateTime : Date,
    val reminderTime:Int?
)

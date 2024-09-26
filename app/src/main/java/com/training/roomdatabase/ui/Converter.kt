package com.training.roomdatabase.ui

import android.provider.ContactsContract.Data
import androidx.room.TypeConverter
import java.util.Date

class Converter {

    @TypeConverter
    fun dateToLong(date:Date) :Long{
        return date.time
    }

    @TypeConverter
    fun longToDate(long:Long) :Date{
        return Date(long)
    }
}
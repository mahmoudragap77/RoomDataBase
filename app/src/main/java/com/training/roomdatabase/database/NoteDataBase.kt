package com.training.roomdatabase.database

import android.content.Context
import androidx.room.AutoMigration
import androidx.room.Database
import androidx.room.RenameColumn
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.room.migration.AutoMigrationSpec
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.training.roomdatabase.ui.Converter

@Database(entities = [Note::class], version = 3 , autoMigrations = [AutoMigration(from = 2, to = 3 , spec = NoteDataBase.MIGRATION1_2PEC::class)])
@TypeConverters(Converter::class)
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
           return Room.databaseBuilder(context,NoteDataBase::class.java,"database")
//               .addMigrations(MIGRATION_1_2)
               .build()
       }

//       private val MIGRATION_1_2 = object :Migration(1,2){
//           override fun migrate(db: SupportSQLiteDatabase) {
//               db.execSQL("ALTER TABLE NOTES_TABLE ADD COLUMN reminderTime INTEGER NOT NULL DEFAULT 0")
//           }

//       }
   }

    @RenameColumn(
        tableName = "NOTES_TABLE",
        fromColumnName = "date",
        toColumnName = "dateTime"
    )
    class MIGRATION1_2PEC : AutoMigrationSpec
}
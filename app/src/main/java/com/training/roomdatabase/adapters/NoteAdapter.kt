package com.training.roomdatabase.adapters

import com.training.roomdatabase.R
import com.training.roomdatabase.base.BaseAdapter
import com.training.roomdatabase.base.BaseInterActionListener
import com.training.roomdatabase.database.Note

class NoteAdapter(items :List<Note>, listener:NoteInterAction) :BaseAdapter<Note>(items,listener) {
    override val layoutId = R.layout.note_item
}
interface NoteInterAction :BaseInterActionListener
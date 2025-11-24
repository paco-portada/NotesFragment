package com.example.notesfragment

import com.example.notesfragment.model.Note

interface ListNoteFragmentCallback {
    fun onNoteView(note: Note?)
}
package com.example.notesfragment.adapter

import com.example.notesfragment.model.Note

fun interface OnItemClickListener {
    fun onItemClick(note: Note?)
}
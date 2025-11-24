package com.example.notesfragment.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.notesfragment.databinding.ItemNoteBinding
import com.example.notesfragment.model.Note

class NoteViewHolder(view: View) : RecyclerView.ViewHolder(view) {
    var binding: ItemNoteBinding = ItemNoteBinding.bind(view)

    fun render(note: Note, listener: OnItemClickListener) {
        binding.title.text = note.title
        binding.content.text = note.content
        itemView.setOnClickListener { listener.onItemClick(note) }
    }

}
package com.example.notesfragment.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.notesfragment.R
import com.example.notesfragment.model.Note

class NoteAdapter(
    private val list: MutableList<Note>,
    private val listener: OnItemClickListener) :
    RecyclerView.Adapter<NoteViewHolder?>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val itemView: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_note, parent, false)

        return NoteViewHolder(itemView)
    }

    //Método que vincula cada dato con la vista
    public override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val note: Note = list[position]

        holder.render(note, listener)
    }

    override fun getItemCount(): Int {
        return list.size
    }
}
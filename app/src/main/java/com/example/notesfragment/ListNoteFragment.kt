package com.example.notesfragment

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.NonNull
import androidx.annotation.Nullable
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.notesfragment.adapter.NoteAdapter
import com.example.notesfragment.adapter.OnItemClickListener
import com.example.notesfragment.databinding.FragmentListNoteBinding
import com.example.notesfragment.model.NotesProvider

class ListNoteFragment : Fragment() {

    private lateinit var binding: FragmentListNoteBinding
    lateinit private var listener: OnItemClickListener
    lateinit private var callback: ListNoteFragmentCallback

    companion object {
        const val TAG: String = "ListNoteFragment"
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentListNoteBinding.inflate(inflater, container, false)
        return binding.root
    }


    public override fun onViewCreated(@NonNull view: View, @Nullable savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvnote.setLayoutManager(
            LinearLayoutManager(
                getActivity(),
                LinearLayoutManager.VERTICAL,
                false
            )
        )
        // This works because OnItemClickListener is a functional (or SAM - Single Abstract Method) interface.
        // Kotlin allows you to represent such interfaces with a lambda, making the code much cleaner and more readable
        listener = OnItemClickListener { note -> callback.onNoteView(note) }

        binding.rvnote.setAdapter(NoteAdapter(NotesProvider.list, listener))
    }

    override fun onAttach(context: Context) {
        super.onAttach(context)

        try {
            callback = context as ListNoteFragmentCallback
        } catch (e: ClassCastException) {
            throw ClassCastException("$context must implement ListNoteFragmentCallback")
        }
    }

    override fun onDetach() {
        super.onDetach()
        // listener = null
    }

}
package com.example.notesfragment

import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.annotation.NonNull
import androidx.annotation.Nullable
import androidx.annotation.RequiresApi
import com.example.notesfragment.databinding.FragmentViewNoteBinding
import com.example.notesfragment.model.Note

class ViewNoteFragment : Fragment() {
    private lateinit var binding: FragmentViewNoteBinding
    private lateinit var callback: ListNoteFragmentCallback

    companion object {
        const val TAG_NOTE: String = "Note"
        // const val TAG_VIEWNOTEFRAGMENT: String = "ViewNoteFragment"
    }

    fun newInstance(bundle: Bundle?): Fragment {
        val fragment = ViewNoteFragment()

        if (bundle != null) {
            fragment.setArguments(bundle)
        }
        return fragment
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentViewNoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    @RequiresApi(Build.VERSION_CODES.TIRAMISU)
    override fun onViewCreated(@NonNull view: View, @Nullable savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (getArguments() != null) {
            val note: Note? =
                requireArguments().getParcelable(TAG_NOTE, Note::class.java)
            binding.tvTitle.text = note?.title
            binding.tvContent.text = note?.content
        }

    }

}
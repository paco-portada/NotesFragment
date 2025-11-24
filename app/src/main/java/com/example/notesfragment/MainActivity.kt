package com.example.notesfragment

import android.os.Bundle
import android.view.Menu
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentTransaction
import com.example.notesfragment.databinding.ActivityMainBinding
import com.example.notesfragment.model.Note

class MainActivity : AppCompatActivity(), ListNoteFragmentCallback {
    private lateinit var binding: ActivityMainBinding

    lateinit private var viewNoteFragment: ViewNoteFragment

    companion object {
        const val TAG_NOTE: String = "Note"
        const val TAG_VIEWNOTEFRAGMENT: String = "ViewNoteFragment"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // setContentView(R.layout.activity_main)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        // toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(binding.toolbar)

        val fm: FragmentManager = supportFragmentManager
        val ft: FragmentTransaction = fm.beginTransaction()
        ft.replace(R.id.fragmentcontainer, ListNoteFragment(), ListNoteFragment.TAG)
        ft.addToBackStack(null)
        ft.commit()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onNoteView(note: Note?) {
        val fragmentManager: FragmentManager = supportFragmentManager
        lateinit var fragmentTransaction: FragmentTransaction
        lateinit var bundle: Bundle

        if (fragmentManager.findFragmentByTag(TAG_VIEWNOTEFRAGMENT) == null) {
            viewNoteFragment = ViewNoteFragment()
        }

        if (note != null) {
            bundle = Bundle()
            bundle.putParcelable(TAG_NOTE, note)
            viewNoteFragment = (viewNoteFragment.newInstance(bundle) as ViewNoteFragment?)!!
        }

        fragmentTransaction = fragmentManager.beginTransaction()
        fragmentTransaction.add(R.id.fragmentcontainer, viewNoteFragment, TAG_VIEWNOTEFRAGMENT)
        fragmentTransaction.replace(R.id.fragmentcontainer, viewNoteFragment, TAG_VIEWNOTEFRAGMENT)
        fragmentTransaction.addToBackStack(null)
        fragmentTransaction.commit()
    }

}
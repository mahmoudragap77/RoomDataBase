package com.training.roomdatabase.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.training.roomdatabase.ui.NoteViewModel
import com.training.roomdatabase.R
import com.training.roomdatabase.base.BaseAdapter
import com.training.roomdatabase.base.BaseInterActionListener
import com.training.roomdatabase.database.Note
import com.training.roomdatabase.databinding.FragmentNoteBinding


class NoteFragment : Fragment() {

    private lateinit var binding: FragmentNoteBinding
    private val viewModel by activityViewModels<NoteViewModel>()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        binding = FragmentNoteBinding.inflate(layoutInflater)
        binding.viewModel = viewModel
        binding.lifecycleOwner = this
        binding.recyclerView.layoutManager = LinearLayoutManager(context)

        // Observe data from ViewModel
        viewModel.notes.observe(viewLifecycleOwner) { data ->
            // Check if adapter is already set
            if (binding.recyclerView.adapter == null) {
                // Set adapter for the first time
                binding.recyclerView.adapter = object : BaseAdapter<Note>(data, object :
                    BaseInterActionListener {}) {
                    override val layoutId = R.layout.note_item // Define your item layout here
                }
            } else {
                // Update adapter with new data
                (binding.recyclerView.adapter as BaseAdapter<Note>).setItems(data)
            }
        }


        return binding.root
    }


}
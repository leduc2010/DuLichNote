package com.duc.dulichnote.view.fragment;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;

import com.duc.dulichnote.adapter.NoteAdapter;
import com.duc.dulichnote.databinding.NoteFrgBinding;
import com.duc.dulichnote.viewmodel.NoteVM;

public class NotesFrg extends BaseFrg<NoteFrgBinding, NoteVM> {
    private NoteAdapter adapter;

    @Override
    protected Class<NoteVM> getClassViewModel() {
        return NoteVM.class;
    }

    @Override
    protected void initView() {
        adapter = new NoteAdapter();
        binding.rvNotes.setLayoutManager(new LinearLayoutManager(context));
        binding.rvNotes.setAdapter(adapter);

        viewModel.getNotesLiveData().observe(getViewLifecycleOwner(), notes -> {
            adapter.setData(notes);
        });
        viewModel.loadAllNotes();

        viewModel.getNotesLiveData().observe(getViewLifecycleOwner(), notes -> {
            adapter.setData(notes);
        });
    }

    @Override
    protected NoteFrgBinding initViewBinding(LayoutInflater inflater, ViewGroup container) {
        return NoteFrgBinding.inflate(inflater, container, false);
    }
}

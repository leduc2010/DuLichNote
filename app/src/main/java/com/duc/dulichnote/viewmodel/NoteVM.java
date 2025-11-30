package com.duc.dulichnote.viewmodel;

import androidx.lifecycle.MutableLiveData;

import com.duc.dulichnote.App;
import com.duc.dulichnote.db.DAO.NoteDAO;
import com.duc.dulichnote.db.entites.Note;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class NoteVM extends BaseViewModel {
    private final NoteDAO noteDao;
    private final MutableLiveData<List<Note>> notesLiveData = new MutableLiveData<>();
    private final ExecutorService executor = Executors.newSingleThreadExecutor();
    public MutableLiveData<List<Note>> getNotesLiveData() {
        return notesLiveData;
    }

    public NoteVM() {
        noteDao = App.getInstance().getDb().noteDao();
    }

    public void addNote(String placeName, String content) {
        executor.execute(() -> {
            Note note = new Note(placeName, content);
            noteDao.insert(note);
            loadAllNotes();
        });
    }

    public void loadAllNotes() {
        executor.execute(() -> {
            List<Note> list = noteDao.getAllNotes();
            notesLiveData.postValue(list);
        });
    }
}


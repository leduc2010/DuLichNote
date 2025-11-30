package com.duc.dulichnote.db.DAO;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.duc.dulichnote.db.entites.Note;

import java.util.List;

@Dao
public interface NoteDAO {
    @Insert
    void insert(Note note);

    @Delete
    void delete(Note note);

    @Query("SELECT * FROM Note WHERE placeName = :placeName")
    List<Note> getNotesByPlace(String placeName);

    @Query("SELECT * FROM Note")
    List<Note> getAllNotes();
}

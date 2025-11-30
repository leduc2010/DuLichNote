package com.duc.dulichnote.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.duc.dulichnote.db.DAO.NoteDAO;
import com.duc.dulichnote.db.entites.Note;


@Database(entities = {Note.class}, version = 1)
public abstract class AppDB extends RoomDatabase {
    public abstract NoteDAO noteDao();
}
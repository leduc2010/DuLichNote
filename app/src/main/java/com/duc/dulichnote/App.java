package com.duc.dulichnote;

import android.app.Application;

import androidx.room.Room;

import com.duc.dulichnote.db.AppDB;

public class App extends Application {
    private static App instance;
    private Storage storage;
    private AppDB db;

    public Storage getStorage() {
        return storage;
    }

    public static App getInstance() {
        return instance;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instance = this;
        storage = new Storage();
        db = Room.databaseBuilder(this, AppDB.class, "Note")
                .build();
    }

    public AppDB getDb() {
        return db;
    }
}

package com.wearsharecampus.simpleinventory.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.wearsharecampus.simpleinventory.data.dao.ItemDao;
import com.wearsharecampus.simpleinventory.data.models.Item;

@Database(entities = {Item.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase INSTANCE;

    public static AppDatabase getInstance(Context context) {
        // Use synchronized to prevent multiple instances on different threads
        synchronized (AppDatabase.class) {
            if (INSTANCE == null) {
                INSTANCE = Room.databaseBuilder(
                        context.getApplicationContext(),
                        AppDatabase.class,
                        "app_database"
                ).build();
            }
        }
        return INSTANCE;
    }

    public abstract ItemDao itemDao();
}

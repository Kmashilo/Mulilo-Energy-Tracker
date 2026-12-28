package com.example.itmbaassignment.data;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {PowerRecord.class}, version = 1)
public abstract class MuliloDatabase extends RoomDatabase {
    private static MuliloDatabase instance;

    public abstract RecordDao recordDao();

    public static synchronized MuliloDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            MuliloDatabase.class, "mulilo_db")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }

    // Small helper method for the database
    public static MuliloDatabase getDb(Context context) {
        return getInstance(context);
    }
}
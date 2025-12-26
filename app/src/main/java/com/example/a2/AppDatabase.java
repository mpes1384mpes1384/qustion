package com.example.a2;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {QuestionEntity.class}, version = 6, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    private static AppDatabase instance;

    public abstract QuizDao quizDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                            context.getApplicationContext(),
                            AppDatabase.class,
                            "quiz_db"
                    )
                    .fallbackToDestructiveMigration() // ← حذف دیتابیس قبلی در صورت تغییر schema
                    .allowMainThreadQueries()         // ← فقط برای توسعه، در پروژه واقعی از Thread جدا استفاده کن
                    .build();
        }
        return instance;
    }
}

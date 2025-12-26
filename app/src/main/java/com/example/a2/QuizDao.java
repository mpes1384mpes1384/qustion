package com.example.a2;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface QuizDao {

    @Query("SELECT * FROM quiz_table")
    List<QuestionEntity> getAllQuestions();

    @Insert
    void insertQuestions(QuestionEntity... questions);
}

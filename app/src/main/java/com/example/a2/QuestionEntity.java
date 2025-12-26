package com.example.a2;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;

@Entity(tableName = "quiz_table")
@TypeConverters(Converters.class)  // اضافه کردن TypeConverter
public class QuestionEntity {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String questionText;
    public String[] options;  // آرایه ۴ گزینه‌ای
    public int correctAnswerIndex;

    public QuestionEntity(String questionText, String[] options, int correctAnswerIndex) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswerIndex = correctAnswerIndex;
    }
}

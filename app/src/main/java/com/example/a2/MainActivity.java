package com.example.a2;

import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView questionText;
    private Button option1, option2, option3, option4;
    private ProgressBar timerBar;

    private AppDatabase db;
    private List<QuestionEntity> questions = new ArrayList<>();
    private int currentIndex = 0;
    private int correctCount = 0;
    private CountDownTimer timer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        questionText = findViewById(R.id.questionText);
        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);
        timerBar = findViewById(R.id.timerBar);

        db = AppDatabase.getInstance(this);

        if (db.quizDao().getAllQuestions().isEmpty()) {
            seedDatabase();
        }

        questions = db.quizDao().getAllQuestions();
        showQuestion();

        option1.setOnClickListener(v -> answer(0));
        option2.setOnClickListener(v -> answer(1));
        option3.setOnClickListener(v -> answer(2));
        option4.setOnClickListener(v -> answer(3));
    }

    private void showQuestion() {
        resetColors();
        QuestionEntity q = questions.get(currentIndex);

        questionText.setText(q.questionText);
        option1.setText(q.options[0]);
        option2.setText(q.options[1]);
        option3.setText(q.options[2]);
        option4.setText(q.options[3]);

        startTimer();
    }

    private void answer(int selected) {
        if (timer != null) timer.cancel();
        QuestionEntity q = questions.get(currentIndex);

        if (selected == q.correctAnswerIndex) {
            correctCount++;
            setColor(selected, Color.GREEN);
        } else if (selected != -1) {
            setColor(selected, Color.RED);
            setColor(q.correctAnswerIndex, Color.GREEN);
        } else {
            setColor(q.correctAnswerIndex, Color.GREEN);
        }

        option1.postDelayed(() -> {
            currentIndex++;
            if (currentIndex < questions.size()) {
                showQuestion();
            } else {
                showResult();
            }
        }, 1500);
    }

    private void setColor(int index, int color) {
        if (index == 0) option1.setBackgroundColor(color);
        if (index == 1) option2.setBackgroundColor(color);
        if (index == 2) option3.setBackgroundColor(color);
        if (index == 3) option4.setBackgroundColor(color);
    }

    private void resetColors() {
        option1.setBackgroundColor(Color.LTGRAY);
        option2.setBackgroundColor(Color.LTGRAY);
        option3.setBackgroundColor(Color.LTGRAY);
        option4.setBackgroundColor(Color.LTGRAY);
    }

    private void showResult() {
        questionText.setText("پاسخ صحیح: " + correctCount + "/" + questions.size());
        option1.setVisibility(View.GONE);
        option2.setVisibility(View.GONE);
        option3.setVisibility(View.GONE);
        option4.setVisibility(View.GONE);
        timerBar.setVisibility(View.GONE);
    }

    private void seedDatabase() {
        db.quizDao().insertQuestions(
                new QuestionEntity("پایتخت ایران کدام است؟", new String[]{"تهران","اصفهان","شیراز","تبریز"},0),
                new QuestionEntity("رنگ آسمان چیست؟", new String[]{"آبی","سبز","قرمز","زرد"},1),
                new QuestionEntity("پایتخت فرانسه کدام است؟", new String[]{"رم","لندن","پاریس","برلین"},3),
                new QuestionEntity("بزرگ‌ترین قاره جهان کدام است؟", new String[]{"آسیا","آفریقا","اروپا","آمریکا"},0),
                new QuestionEntity("عدد π تقریبا برابر است با؟", new String[]{"3.14","2.71","1.41","1.73"},0),
                new QuestionEntity("رنگ پرچم ژاپن چیست؟", new String[]{"سفید و قرمز","آبی و سفید","مشکی و زرد","سبز و قرمز"},0),
                new QuestionEntity("بزرگ‌ترین سیاره منظومه شمسی کدام است؟", new String[]{"مشتری","زحل","زمین","مریخ"},0),
                new QuestionEntity("فلز اصلی در باتری‌ها چیست؟", new String[]{"لیتیوم","آهن","مس","آلومینیوم"},0),
                new QuestionEntity("بیشترین زبان مادری در جهان چیست؟", new String[]{"چینی","انگلیسی","هندی","عربی"},0),
                new QuestionEntity("کدام حیوان سریع‌ترین است؟", new String[]{"یوزپلنگ","شیر","خرس","اسب"},0)
        );
    }

    private void startTimer() {
        timerBar.setProgress(100);
        timer = new CountDownTimer(10000, 100) { // 10 ثانیه
            @Override
            public void onTick(long millisUntilFinished) {
                timerBar.setProgress((int) (millisUntilFinished / 100));
            }
            @Override
            public void onFinish() {
                answer(-1); // زمان تمام شد، بدون انتخاب
            }
        };
        timer.start();
    }
}

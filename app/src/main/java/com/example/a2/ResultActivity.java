package com.example.a2;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView resultText = findViewById(R.id.resultText);
        RelativeLayout root = findViewById(R.id.resultRoot);

        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);

        resultText.setText("تعداد جواب درست: " + score + " از " + total);

        if (score >= 8) {
            Random r = new Random();
            root.setBackgroundColor(Color.rgb(
                    r.nextInt(256),
                    r.nextInt(256),
                    r.nextInt(256)
            ));
        }
    }
}


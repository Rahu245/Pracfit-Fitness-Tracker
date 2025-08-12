package com.example.pracfit;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView caloriesBurntView;
    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        caloriesBurntView = findViewById(R.id.textView5);

        String workoutName = getIntent().getStringExtra("workoutName");
        int workoutTime = getIntent().getIntExtra("workoutTime", 0);
        int caloriesBurnt = getIntent().getIntExtra("caloriesBurnt", 0);

        caloriesBurntView.setText("Workout Name: " + workoutName + "\n" +
                "Workout Time: " + workoutTime + " mins" + "\n" +
                "Calories Burnt: " + caloriesBurnt);
    }
}

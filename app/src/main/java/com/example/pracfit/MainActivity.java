package com.example.pracfit;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    private EditText workoutNameInput;
    private EditText workoutTimeInput;
    private EditText goalWeightInput;
    Fragment frag;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        workoutNameInput = findViewById(R.id.editTextText);
        workoutTimeInput = findViewById(R.id.editTextText3);
        goalWeightInput = findViewById(R.id.editTextText2);
        Button addWorkoutButton = findViewById(R.id.button2);
        Button addGoalWeightButton = findViewById(R.id.button);
        Button calculateCaloriesButton = findViewById(R.id.button3);



        calculateCaloriesButton.setOnClickListener(v -> {
            String workoutName = workoutNameInput.getText().toString().trim();
            String workoutTimeStr = workoutTimeInput.getText().toString().trim();

            if (workoutName.isEmpty() || workoutTimeStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                int workoutTime = Integer.parseInt(workoutTimeStr);
                int caloriesBurnt = calculateCalories(workoutTime);

                Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                intent.putExtra("workoutName", workoutName);
                intent.putExtra("workoutTime", workoutTime);
                intent.putExtra("caloriesBurnt", caloriesBurnt);
                startActivity(intent);

            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this, "Invalid workout time", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private int calculateCalories(int workoutTime) {
        return workoutTime * 5; // Example: 5 calories burnt per minute
    }
    public void changeFragment(View v) {

        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        if (v==findViewById(R.id.button)) {
            frag = new BlankFragment();
            ft.replace(R.id.fragmentContainerView, frag);
            ft.commit();
        } else if (v ==findViewById(R.id.button2)) {
            frag = new BlankFragment2();
            ft.replace(R.id.fragmentContainerView, frag);
            ft.commit();
        }
    }
}
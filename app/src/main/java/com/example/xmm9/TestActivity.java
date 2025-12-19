package com.example.xmm9;

import android.os.Bundle;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TestActivity extends AppCompatActivity {

    private AppCompatButton option1, option2, option3, option4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_test);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        option1 = findViewById(R.id.option1);
        option2 = findViewById(R.id.option2);
        option3 = findViewById(R.id.option3);
        option4 = findViewById(R.id.option4);

        final int correctAnswerId = R.id.option3;

        View.OnClickListener clickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AppCompatButton clickedButton = (AppCompatButton) v;

                if (v.getId() == correctAnswerId) {
                    startActivity(new Intent(TestActivity.this, WinActivity.class));
                    finish();
                } else {
                    clickedButton.setBackgroundResource(R.drawable.button_error);
                    clickedButton.setTextColor(getColor(R.color.white));

                    Toast.makeText(TestActivity.this, "Ошибка! Попробуй ещё раз.", Toast.LENGTH_SHORT).show();

                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            clickedButton.setBackgroundResource(R.drawable.button_normal);
                            clickedButton.setTextColor(getColor(R.color.black));
                        }
                    }, 1500);
                }
            }
        };

        option1.setOnClickListener(clickListener);
        option2.setOnClickListener(clickListener);
        option3.setOnClickListener(clickListener);
        option4.setOnClickListener(clickListener);

    }
}
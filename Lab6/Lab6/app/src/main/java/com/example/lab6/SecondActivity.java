package com.example.lab6;

import android.os.Bundle;
import android.widget.Button;
import com.example.lab6.R;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> {
            finish(); // Quay lại MainActivity
            overridePendingTransition(R.anim.activity_anim_fade_in, R.anim.activity_amin_fade_out);
        });
    }
}

package com.example.androiduitesting;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShowActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_show);

        // Retrieve the city name passed from MainActivity
        String cityName = getIntent().getStringExtra("CITY_NAME");

        // Find the TextView and set the city name
        TextView cityDisplay = findViewById(R.id.city_display_text);
        cityDisplay.setText(cityName);

        // Set up the back button to return to MainActivity
        Button backButton = findViewById(R.id.button_back);
        backButton.setOnClickListener(v -> finish());
    }
}

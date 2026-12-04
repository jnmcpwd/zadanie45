package com.example.myapplication;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.widget.Button;
import android.widget.TextView;
import android.widget.FrameLayout;

public class MainActivity extends Activity {

    TextView tvText;
    Button btnChangeText, btnChangeColor, btnChangeBg;
    FrameLayout rootLayout;

    int textIndex = 0;
    int colorIndex = 0;
    int bgIndex = 0;

    String[] texts = {
            "Witaj w aplikacji!",
            "To jest drugi tekst!",
            "To jest trzeci tekst!"
    };

    int[] colors = {
            Color.BLACK,
            Color.BLUE,
            Color.RED
    };

    int[] backgrounds = {
            Color.WHITE,
            Color.YELLOW,
            Color.LTGRAY
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvText = findViewById(R.id.tvText);
        btnChangeText = findViewById(R.id.btnChangeText);
        btnChangeColor = findViewById(R.id.btnChangeColor);
        btnChangeBg = findViewById(R.id.btnChangeBg);
        rootLayout = findViewById(R.id.rootLayout);

        btnChangeText.setOnClickListener(v -> {
            textIndex = (textIndex + 1) % texts.length;
            tvText.setText(texts[textIndex]);
        });

        btnChangeColor.setOnClickListener(v -> {
            colorIndex = (colorIndex + 1) % colors.length;
            tvText.setTextColor(colors[colorIndex]);
        });

        btnChangeBg.setOnClickListener(v -> {
            bgIndex = (bgIndex + 1) % backgrounds.length;
            rootLayout.setBackgroundColor(backgrounds[bgIndex]);
        });
    }
}


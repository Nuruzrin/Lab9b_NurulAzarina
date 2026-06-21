package com.example.lab9b_nurulazarina;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView resultText;
    Button openBtn, backBtn;
    String scannedResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        resultText = findViewById(R.id.resultText);
        openBtn = findViewById(R.id.openBtn);
        backBtn = findViewById(R.id.backBtn);

        scannedResult = getIntent().getStringExtra("result");

        resultText.setText(scannedResult);

        openBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(scannedResult));
            startActivity(intent);
        });

        backBtn.setOnClickListener(v -> finish());
    }
}
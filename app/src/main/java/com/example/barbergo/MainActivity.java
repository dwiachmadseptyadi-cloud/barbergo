package com.example.barbergo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // PERBAIKAN: Menggunakan ID yang sesuai dengan XML baru (btnAddBooking)
        Button btnAddBooking = findViewById(R.id.btnAddBooking);

        btnAddBooking.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    BookingActivity.class
            );
            startActivity(intent);
        });
    }
}
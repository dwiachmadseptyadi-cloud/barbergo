package com.example.barbergo;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class BookingActivity extends AppCompatActivity {

    EditText etNama, etTanggal, etWaktu;
    CheckBox cbPotong, cbCreambath, cbJenggot;
    Spinner spBarber;
    TextView btnClose;
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // ⚠️ PASTIKAN NAMA FILE INI BENAR
        setContentView(R.layout.activity_booking);

        etNama = findViewById(R.id.etNama);
        etTanggal = findViewById(R.id.etTanggal);
        etWaktu = findViewById(R.id.etWaktu);

        cbPotong = findViewById(R.id.cbPotong);
        cbCreambath = findViewById(R.id.cbCreambath);
        cbJenggot = findViewById(R.id.cbJenggot);

        spBarber = findViewById(R.id.spBarber);
        btnClose = findViewById(R.id.btnClose);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Spinner barber
        String[] barber = {
                "Pilih Barber",
                "Andi ⭐⭐⭐⭐",
                "Budi ⭐⭐⭐⭐⭐",
                "Rizky ⭐⭐⭐⭐"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                barber
        );
        spBarber.setAdapter(adapter);

        // Close
        btnClose.setOnClickListener(v -> finish());

        // Date picker
        etTanggal.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this,
                    (view, y, m, d) ->
                            etTanggal.setText(d + "-" + (m + 1) + "-" + y),
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Time picker
        etWaktu.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this,
                    (view, h, m) ->
                            etWaktu.setText(h + ":" + String.format("%02d", m)),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    true
            ).show();
        });

        btnSimpan.setOnClickListener(v ->
                Toast.makeText(this,
                        "Janji temu berhasil disimpan",
                        Toast.LENGTH_SHORT).show()
        );
    }
}

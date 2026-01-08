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
    TextView btnClose; // Tombol kembali di header
    Button btnSimpan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        // Inisialisasi View
        etNama = findViewById(R.id.etNama);
        etTanggal = findViewById(R.id.etTanggal);
        etWaktu = findViewById(R.id.etWaktu);
        cbPotong = findViewById(R.id.cbPotong);
        cbCreambath = findViewById(R.id.cbCreambath);
        cbJenggot = findViewById(R.id.cbJenggot);
        spBarber = findViewById(R.id.spBarber);

        // Sesuaikan ID ini dengan XML baru
        btnClose = findViewById(R.id.btnClose);
        btnSimpan = findViewById(R.id.btnSimpan);

        // Data Dummy Barber
        String[] barber = {
                "- Pilih Barber Favorit -",
                "Andi (Expert Cut)",
                "Budi (Top Stylist)",
                "Rizky (Junior Barber)"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                barber
        );
        spBarber.setAdapter(adapter);

        // Tombol Kembali
        btnClose.setOnClickListener(v -> finish());

        // Logika Date Picker
        etTanggal.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this,
                    (view, y, m, d) ->
                            etTanggal.setText(String.format("%02d-%02d-%d", d, m + 1, y)),
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
            ).show();
        });

        // Logika Time Picker
        etWaktu.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new TimePickerDialog(this,
                    (view, h, m) ->
                            etWaktu.setText(String.format("%02d:%02d", h, m)),
                    cal.get(Calendar.HOUR_OF_DAY),
                    cal.get(Calendar.MINUTE),
                    true
            ).show();
        });

        // Tombol Simpan
        btnSimpan.setOnClickListener(v -> {
            if (etNama.getText().toString().isEmpty()) {
                etNama.setError("Nama harus diisi");
                return;
            }
            Toast.makeText(this, "Booking Berhasil Disimpan!", Toast.LENGTH_SHORT).show();
            finish(); // Kembali ke menu utama setelah simpan
        });
    }
}
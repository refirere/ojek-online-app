package com.example.go21;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddDriverActivity extends AppCompatActivity {

    EditText etNama, etKendaraan, etNoHp, etStatus;
    Button btnSimpan;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_driver);

        etNama = findViewById(R.id.etNama);
        etKendaraan = findViewById(R.id.etKendaraan);
        etNoHp = findViewById(R.id.etNoHp);
        etStatus = findViewById(R.id.etStatus);
        btnSimpan = findViewById(R.id.btnSimpan);

        db = new DatabaseHelper(this);

        btnSimpan.setOnClickListener(v -> {
            boolean inserted = db.insertDriver(
                    etNama.getText().toString(),
                    etKendaraan.getText().toString(),
                    etNoHp.getText().toString(),
                    etStatus.getText().toString()
            );

            if (inserted) {
                Toast.makeText(this, "Driver berhasil ditambahkan", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal menambahkan driver", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

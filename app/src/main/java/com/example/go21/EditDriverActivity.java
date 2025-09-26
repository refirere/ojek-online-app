package com.example.go21;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class EditDriverActivity extends AppCompatActivity {

    EditText etNama, etKendaraan, etNoHp, etStatus;
    Button btnUpdate, btnDelete;
    DatabaseHelper db;
    int id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_driver);

        etNama = findViewById(R.id.etNama);
        etKendaraan = findViewById(R.id.etKendaraan);
        etNoHp = findViewById(R.id.etNoHp);
        etStatus = findViewById(R.id.etStatus);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        db = new DatabaseHelper(this);

        id = getIntent().getIntExtra("ID", 0);
        etNama.setText(getIntent().getStringExtra("NAMA"));
        etKendaraan.setText(getIntent().getStringExtra("KENDARAAN"));
        etNoHp.setText(getIntent().getStringExtra("NOHP"));
        etStatus.setText(getIntent().getStringExtra("STATUS"));

        btnUpdate.setOnClickListener(v -> {
            boolean updated = db.updateDriver(id,
                    etNama.getText().toString(),
                    etKendaraan.getText().toString(),
                    etNoHp.getText().toString(),
                    etStatus.getText().toString());

            if (updated) {
                Toast.makeText(this, "Driver berhasil diupdate", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal update driver", Toast.LENGTH_SHORT).show();
            }
        });

        btnDelete.setOnClickListener(v -> {
            boolean deleted = db.deleteDriver(id);
            if (deleted) {
                Toast.makeText(this, "Driver berhasil dihapus", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Gagal hapus driver", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

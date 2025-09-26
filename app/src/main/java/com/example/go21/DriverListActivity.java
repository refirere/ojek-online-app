package com.example.go21;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;

import java.util.ArrayList;

public class DriverListActivity extends AppCompatActivity {

    DatabaseHelper db;
    DriverAdapter adapter;
    ArrayList<Driver> driverList;
    ListView listView;
    Button btnTambah;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_driver_list);

        db = new DatabaseHelper(this);
        listView = findViewById(R.id.listView);
        btnTambah = findViewById(R.id.btnTambah);

        loadDrivers();

        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddDriverActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDrivers();
    }

    private void loadDrivers() {
        driverList = db.getAllDrivers();
        adapter = new DriverAdapter(this, driverList);
        listView.setAdapter(adapter);
    }
}

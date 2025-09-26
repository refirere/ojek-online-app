package com.example.go21;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import android.widget.BaseAdapter;

import java.util.ArrayList;

public class DriverAdapter extends BaseAdapter {
    private Context context;
    private ArrayList<Driver> driverList;

    public DriverAdapter(Context context, ArrayList<Driver> driverList) {
        this.context = context;
        this.driverList = driverList;
    }

    @Override
    public int getCount() {
        return driverList.size();
    }

    @Override
    public Object getItem(int position) {
        return driverList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return driverList.get(position).getId();
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Driver driver = driverList.get(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_driver, parent, false);
        }

        TextView tvNama = convertView.findViewById(R.id.tvNama);
        TextView tvKendaraan = convertView.findViewById(R.id.tvKendaraan);

        tvNama.setText(driver.getNama());
        tvKendaraan.setText(driver.getKendaraan());

        convertView.setOnClickListener(v -> {
            Intent intent = new Intent(context, EditDriverActivity.class);
            intent.putExtra("ID", driver.getId());
            intent.putExtra("NAMA", driver.getNama());
            intent.putExtra("KENDARAAN", driver.getKendaraan());
            intent.putExtra("NOHP", driver.getNohp());
            intent.putExtra("STATUS", driver.getStatus());
            context.startActivity(intent);
        });

        return convertView;
    }
}

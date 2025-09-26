package com.example.go21;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "go21.db";
    private static final int DATABASE_VERSION = 1;
    private static final String TABLE_DRIVER = "drivers";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTable = "CREATE TABLE " + TABLE_DRIVER + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nama TEXT," +
                "kendaraan TEXT," +
                "nohp TEXT," +
                "status TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_DRIVER);
        onCreate(db);
    }

    public boolean insertDriver(String nama, String kendaraan, String nohp, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("kendaraan", kendaraan);
        cv.put("nohp", nohp);
        cv.put("status", status);
        long result = db.insert(TABLE_DRIVER, null, cv);
        return result != -1;
    }

    public ArrayList<Driver> getAllDrivers() {
        ArrayList<Driver> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM " + TABLE_DRIVER, null);
        if (c.moveToFirst()) {
            do {
                list.add(new Driver(
                        c.getInt(0),
                        c.getString(1),
                        c.getString(2),
                        c.getString(3),
                        c.getString(4)
                ));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    public boolean updateDriver(int id, String nama, String kendaraan, String nohp, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nama", nama);
        cv.put("kendaraan", kendaraan);
        cv.put("nohp", nohp);
        cv.put("status", status);
        int result = db.update(TABLE_DRIVER, cv, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }

    public boolean deleteDriver(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int result = db.delete(TABLE_DRIVER, "id=?", new String[]{String.valueOf(id)});
        return result > 0;
    }
}

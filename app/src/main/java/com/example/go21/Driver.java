package com.example.go21;

public class Driver {
    private int id;
    private String nama;
    private String kendaraan;
    private String nohp;
    private String status;

    public Driver(int id, String nama, String kendaraan, String nohp, String status) {
        this.id = id;
        this.nama = nama;
        this.kendaraan = kendaraan;
        this.nohp = nohp;
        this.status = status;
    }

    public int getId() { return id; }
    public String getNama() { return nama; }
    public String getKendaraan() { return kendaraan; }
    public String getNohp() { return nohp; }
    public String getStatus() { return status; }
}

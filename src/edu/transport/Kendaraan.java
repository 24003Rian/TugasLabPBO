package edu.transport;

public abstract class Kendaraan {
    private String nama;
    private double kecepatanMaks;

    public Kendaraan() {
        // default constructor
    }

    public Kendaraan(String nama, double kecepatanMaks) {
        this.nama = nama;
        this.kecepatanMaks = kecepatanMaks;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getKecepatanMaks() {
        return kecepatanMaks;
    }

    public void setKecepatanMaks(double kecepatanMaks) {
        this.kecepatanMaks = kecepatanMaks;
    }

    public abstract double hitungWaktuTempuh(double jarak);
}

package edu.transport;

public class Motor extends Kendaraan {

    public Motor() {
        // default constructor
    }

    public Motor(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        double kecepatanEfektif = getKecepatanMaks() * 0.9;
        return jarak / kecepatanEfektif;
    }
}

package edu.transport;

public class Mobil extends Kendaraan {

    public Mobil() {
        // default constructor
    }

    public Mobil(String nama, double kecepatanMaks) {
        super(nama, kecepatanMaks);
    }

    @Override
    public double hitungWaktuTempuh(double jarak) {
        double kecepatanEfektif = getKecepatanMaks() * 0.8;
        return jarak / kecepatanEfektif;
    }
}

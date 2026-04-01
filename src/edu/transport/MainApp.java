package edu.transport;

public class MainApp {
    public static void main(String[] args) {
        double jarak = 120.0;
        Mobil mobil = new Mobil("Sedan", 180.0);
        Motor motor = new Motor("Sport", 150.0);

        System.out.println("Perhitungan waktu tempuh " + jarak + " km:");
        System.out.println("Mobil " + mobil.getNama() + " : " + mobil.hitungWaktuTempuh(jarak) + " jam");
        System.out.println("Motor " + motor.getNama() + " : " + motor.hitungWaktuTempuh(jarak) + " jam");
    }
}

package edu.staff;

public class StafAdministrasi extends Pegawai {
    private int jamLembur;

    public StafAdministrasi() {
        // default constructor
    }

    public StafAdministrasi(String nama, double gajiPokok, int jamLembur) {
        super(nama, gajiPokok);
        this.jamLembur = jamLembur;
    }

    public int getJamLembur() {
        return jamLembur;
    }

    public void setJamLembur(int jamLembur) {
        this.jamLembur = jamLembur;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + (jamLembur * 50000);
    }
}

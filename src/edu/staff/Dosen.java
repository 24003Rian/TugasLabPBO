package edu.staff;

public class Dosen extends Pegawai {
    private int jumlahSKS;

    public Dosen() {
        // default constructor
    }

    public Dosen(String nama, double gajiPokok, int jumlahSKS) {
        super(nama, gajiPokok);
        this.jumlahSKS = jumlahSKS;
    }

    public int getJumlahSKS() {
        return jumlahSKS;
    }

    public void setJumlahSKS(int jumlahSKS) {
        this.jumlahSKS = jumlahSKS;
    }

    @Override
    public double hitungGaji() {
        return getGajiPokok() + (jumlahSKS * 150000);
    }
}

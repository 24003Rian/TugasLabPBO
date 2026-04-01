package edu.mahasiswa;

public class Mahasiswa {
    private String nim;
    private String nama;
    private double ipk;

    public Mahasiswa() {
        // default constructor
    }

    public Mahasiswa(String nim, String nama, double ipk) {
        this.nim = nim;
        this.nama = nama;
        this.ipk = ipk;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public double getIpk() {
        return ipk;
    }

    public void setIpk(double ipk) {
        this.ipk = ipk;
    }

    public String getKategoriIPK() {
        double nilai = this.ipk;
        if (nilai >= 3.5) {
            return "Cumlaude";
        } else if (nilai >= 3.0) {
            return "Sangat Memuaskan";
        } else if (nilai >= 2.5) {
            return "Memuaskan";
        }
        return "Perlu Perbaikan";
    }

    @Override
    public String toString() {
        return "Mahasiswa{" +
                "nim='" + nim + '\'' +
                ", nama='" + nama + '\'' +
                ", ipk=" + ipk +
                '}';
    }
}

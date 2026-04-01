package edu.staff;

public class MainApp {
    public static void main(String[] args) {
        Pegawai[] pegawai = new Pegawai[] {
                new Dosen("Dr. Sari", 5_000_000, 12),
                new Dosen("Dr. Wira", 4_800_000, 10),
                new StafAdministrasi("Lina", 3_500_000, 15),
                new StafAdministrasi("Rudi", 3_200_000, 8)
        };

        for (Pegawai pgw : pegawai) {
            System.out.println("Nama Pegawai : " + pgw.getNama());
            System.out.println("Gaji Pokok   : " + pgw.getGajiPokok());
            if (pgw instanceof Dosen) {
                Dosen dosen = (Dosen) pgw;
                System.out.println("Jumlah SKS   : " + dosen.getJumlahSKS());
            } else if (pgw instanceof StafAdministrasi) {
                StafAdministrasi staf = (StafAdministrasi) pgw;
                System.out.println("Jam Lembur   : " + staf.getJamLembur());
            }
            System.out.println("Total Gaji   : " + pgw.hitungGaji());
            System.out.println("---------------------------");
        }
    }
}

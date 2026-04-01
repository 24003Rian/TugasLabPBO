package edu.mahasiswa;

import edu.ecommerce.Order;
import edu.smartdevice.SmartWatch;
import edu.staff.Dosen;
import edu.staff.Pegawai;
import edu.staff.StafAdministrasi;
import edu.transport.Mobil;
import edu.transport.Motor;

public class MainApp {
    public static void main(String[] args) {
        Mahasiswa[] daftar = new Mahasiswa[] {
                new Mahasiswa("23001", "Andi", 3.65),
                new Mahasiswa("23002", "Budi", 3.20),
                new Mahasiswa("23003", "Cici", 2.40)
        };

        for (Mahasiswa mhs : daftar) {
            System.out.println("NIM : " + mhs.getNim());
            System.out.println("Nama: " + mhs.getNama());
            System.out.println("IPK : " + mhs.getIpk());
            System.out.println("Kategori: " + mhs.getKategoriIPK());
            System.out.println("---------------------------");
        }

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

        double jarak = 120.0;
        Mobil mobil = new Mobil("Sedan", 180.0);
        Motor motor = new Motor("Sport", 150.0);

        System.out.println("Perhitungan waktu tempuh " + jarak + " km:");
        System.out.println("Mobil " + mobil.getNama() + " : " + mobil.hitungWaktuTempuh(jarak) + " jam");
        System.out.println("Motor " + motor.getNama() + " : " + motor.hitungWaktuTempuh(jarak) + " jam");

        SmartWatch watch = new SmartWatch(50);
        watch.chargeBattery(30);
        watch.connectWifi("CampusNet");

        System.out.println("SmartWatch status:");
        System.out.println("Battery : " + watch.getBatteryLevel() + "%");
        System.out.println("SSID    : " + watch.getSsid());
        System.out.println("Connected: " + watch.isConnected());

        Order order = new Order("ORD-001", "Putri");
        Order.OrderItem[] items = new Order.OrderItem[] {
                order.new OrderItem("Buku", 75000, 2),
                order.new OrderItem("Pulpen", 5000, 5),
                order.new OrderItem("Tas", 250000, 1)
        };

        order.hitungTotal(items);
        order.tampilkanRincian(items);
    }
}

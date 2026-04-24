package jawaban2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int totalKendaraan = 0;
        double totalSemuaBiaya = 0;
        boolean lanjut = true;

        // Setup kode warna untuk estetika terminal macOS
        String WARNA_HIJAU = "\u001B[32m";
        String WARNA_CYAN = "\u001B[36m";
        String WARNA_MERAH = "\u001B[31m";
        String RESET = "\u001B[0m";

        System.out.println(WARNA_HIJAU + "======== " + WARNA_CYAN + "Welcome to ParkingChan " + WARNA_HIJAU + "========" + RESET + "\n");

        // Looping utama aplikasi
        while (lanjut) {
            System.out.print(WARNA_CYAN + "Enter vehicle type (Motor/Mobil/Truk) : " + RESET);
            String jenis = scanner.next();

            // Bikin objek berdasarkan inputan
            Kendaraan kendaraan = new Kendaraan(jenis);

            System.out.print(WARNA_CYAN + "Enter Duration (Manual/Time): " + RESET);
            String tipeDurasi = scanner.next();

            // Logika pemanggilan Method Overloading berdasarkan pilihan user
            if (tipeDurasi.equalsIgnoreCase("Manual")) {
                System.out.print(WARNA_CYAN + "Enter Duration (in hour): " + RESET);
                int durasi = scanner.nextInt();
                kendaraan.hitungBiaya(durasi); // Panggil method 1 param
            } else if (tipeDurasi.equalsIgnoreCase("Time")) {
                System.out.print(WARNA_CYAN + "Enter entry time : " + RESET);
                int masuk = scanner.nextInt();
                System.out.print(WARNA_CYAN + "Enter exit time  : " + RESET);
                int keluar = scanner.nextInt();
                kendaraan.hitungBiaya(masuk, keluar); // Panggil method 2 param
            } else {
                System.out.println(WARNA_MERAH + "Input tidak valid, silakan ulangi." + RESET);
                continue;
            }

            // Tampilkan setruk parkir individu
            kendaraan.tampilkanRingkasan();

            // Nyimpan data buat final report
            totalKendaraan++;
            totalSemuaBiaya += kendaraan.getTotalBiaya();

            System.out.print(WARNA_CYAN + "Add another vehicle? (y/n): " + RESET);
            String jawaban = scanner.next();
            if (jawaban.equalsIgnoreCase("n")) {
                lanjut = false;
            }
            System.out.println();
        }

        // Cetak laporan akhir pas program ditutup
        System.out.println(WARNA_HIJAU + "======== " + WARNA_CYAN + "FINAL REPORT " + WARNA_HIJAU + "========" + RESET);
        System.out.println(WARNA_CYAN + "Total Vehicle Final      : " + WARNA_MERAH + totalKendaraan + RESET);
        System.out.println(WARNA_CYAN + "Total Parking Fees Final : " + WARNA_MERAH + totalSemuaBiaya + RESET);
        System.out.println(WARNA_CYAN + "Thank You....." + RESET);

        scanner.close();
    }
}
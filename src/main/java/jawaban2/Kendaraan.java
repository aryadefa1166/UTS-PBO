package jawaban2;

public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;
    private double totalBiaya;

    // Constructor: Menerima jenis kendaraan saat objek dibuat
    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan;
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    // Method Overloading 1: Jika durasi diinput langsung (Manual)
    public void hitungBiaya(int durasi) {
        this.durasiParkir = durasi;
        kalkulasiTarif();
    }

    // Method Overloading 2: Jika durasi dihitung dari jam (Time)
    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        this.durasiParkir = jamKeluar - jamMasuk;
        kalkulasiTarif();
    }

    // Logika private buat ngitung diskon biar DRY (Don't Repeat Yourself)
    private void kalkulasiTarif() {
        double tarifPerJam = 0;

        // Pengecekan jenis pakai toLowerCase biar aman dari typo user (Motor/motor/MOTOR)
        switch (jenisKendaraan.toLowerCase()) {
            case "motor": tarifPerJam = 2000; break;
            case "mobil": tarifPerJam = 5000; break;
            case "truk": tarifPerJam = 10000; break;
            default: tarifPerJam = 0;
        }

        double biayaKotor = durasiParkir * tarifPerJam;

        // Validasi diskon 10% kalau parkir lebih dari 5 jam
        if (durasiParkir > 5) {
            this.totalBiaya = biayaKotor * 0.90;
        } else {
            this.totalBiaya = biayaKotor;
        }
    }

    // Method menampilkan ringkasan sesuai poin 1.C di soal (dilengkapi pewarnaan ANSI)
    public void tampilkanRingkasan() {
        String WARNA_KUNING = "\u001B[33m";
        String WARNA_CYAN = "\u001B[36m";
        String WARNA_MERAH = "\u001B[31m";
        String RESET = "\u001B[0m";

        System.out.println(WARNA_KUNING + "\n---- PARKING SUMMARY ----" + RESET);
        System.out.println(WARNA_CYAN + "Vehicle Type    : " + jenisKendaraan + RESET);
        System.out.println(WARNA_CYAN + "Parking Time    : " + durasiParkir + " hour(s)" + RESET);
        System.out.println(WARNA_CYAN + "Total Fee       : " + RESET + WARNA_MERAH + "Rp" + totalBiaya + RESET + "\n");
    }
}
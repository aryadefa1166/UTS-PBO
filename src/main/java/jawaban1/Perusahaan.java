package jawaban1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Perusahaan {
    // Pake ObservableList biar gampang sinkron otomatis sama TableView di UI
    private ObservableList<Karyawan> daftarKaryawan;

    public Perusahaan() {
        this.daftarKaryawan = FXCollections.observableArrayList();
    }

    public ObservableList<Karyawan> getDaftarKaryawan() {
        return daftarKaryawan;
    }

    // Fungsi nambah data sekalian ngecek biar ID gak dobel
    public void tambahKaryawan(Karyawan k) throws Exception {
        if (cariKaryawan(k.getId()) != null) {
            throw new Exception("Gagal: ID Karyawan " + k.getId() + " sudah terdaftar!");
        }
        daftarKaryawan.add(k);
    }

    // Looping sederhana buat nyari karyawan by ID
    public Karyawan cariKaryawan(String id) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) return k;
        }
        return null;
    }

    public void hapusKaryawan(Karyawan k) throws Exception {
        if (!daftarKaryawan.contains(k)) {
            throw new Exception("Gagal: Karyawan tidak ditemukan di sistem!");
        }
        daftarKaryawan.remove(k);
    }

    // Fungsi buat update posisi
    public void ubahPosisiKaryawan(String id, String posisiBaru) throws Exception {
        Karyawan target = cariKaryawan(id);
        if (target == null) {
            throw new Exception("Gagal: Karyawan dengan ID " + id + " tidak ditemukan.");
        }
        target.setPosisi(posisiBaru);
    }

    // Fungsi buat update gaji
    public void ubahGajiKaryawan(String id, double gajiBaru) throws Exception {
        Karyawan target = cariKaryawan(id);
        if (target == null) {
            throw new Exception("Gagal: Karyawan dengan ID " + id + " tidak ditemukan.");
        }
        // Validasi minus otomatis dilempar ke setter di class Karyawan
        target.setGaji(gajiBaru);
    }

    // Looping buat ngitung total semua gaji karyawan (Fitur Bonus)
    public double hitungTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        return total;
    }
}
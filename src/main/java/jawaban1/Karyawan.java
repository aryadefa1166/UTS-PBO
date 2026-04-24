package jawaban1;

public class Karyawan {
    private String id;
    private String nama;
    private String posisi;
    private double gaji;

    // Constructor buat inisialisasi data awal waktu objek dibuat
    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        setGaji(gaji);
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPosisi() { return posisi; }
    public double getGaji() { return gaji; }

    public void setPosisi(String posisi) { this.posisi = posisi; }

    // Validasi biar gaji yang diinput gak bisa minus
    public void setGaji(double gaji) {
        if (gaji >= 0) {
            this.gaji = gaji;
        } else {
            throw new IllegalArgumentException("Gaji tidak boleh negatif.");
        }
    }
}
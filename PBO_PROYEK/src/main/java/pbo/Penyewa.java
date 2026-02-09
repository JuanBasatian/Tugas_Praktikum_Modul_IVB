package pbo;

import java.time.LocalDate;

public class Penyewa {

    private String namaPenyewa;
    private String alamatPenyewa;
    private String noTelponPenyewa;
    private Kendaraan kendaraanDisewa;
    private LocalDate tanggalSewa;
    private LocalDate tanggalKembali;
    private double denda;
    private boolean sewaSopir;
    private double biayaSopir = 100_000; // contoh biaya harian

    public Penyewa() {
    }

    public Penyewa(String namaPenyewa, String alamatPenyewa, String noTelponPenyewa) {
        this.namaPenyewa = namaPenyewa;
        this.alamatPenyewa = alamatPenyewa;
        this.noTelponPenyewa = noTelponPenyewa;
    }

    // Setter
    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    public void setAlamatPenyewa(String alamatPenyewa) {
        this.alamatPenyewa = alamatPenyewa;
    }

    public void setNoTelponPenyewa(String noTelponPenyewa) {
        this.noTelponPenyewa = noTelponPenyewa;
    }

    public void setKendaraanDisewa(Kendaraan kendaraanDisewa) {
        this.kendaraanDisewa = kendaraanDisewa;
    }

    public void setTanggalSewa(LocalDate tanggalSewa) {
        this.tanggalSewa = tanggalSewa;
    }

    public void setTanggalKembali(LocalDate tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    public void setDenda(double denda) {
        this.denda = denda;
    }

    // Getter
    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public String getAlamatPenyewa() {
        return alamatPenyewa;
    }

    public String getNoTelponPenyewa() {
        return noTelponPenyewa;
    }

    public Kendaraan getKendaraanDisewa() {
        return kendaraanDisewa;
    }

    public LocalDate getTanggalSewa() {
        return tanggalSewa;
    }

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public double getDenda() {
        return denda;
    }

    public void setSewaSopir(boolean sewaSopir) {
        this.sewaSopir = sewaSopir;
    }

    public boolean isSewaSopir() {
        return sewaSopir;
    }

    // Method untuk menampilkan semua informasi transaksi penyewaan
    void tampilkanInfo() {
        System.out.println("Nama: " + namaPenyewa);
        System.out.println("Alamat: " + alamatPenyewa);
        System.out.println("No Telepon: " + noTelponPenyewa);
        if (kendaraanDisewa != null) {
            System.out.println("Kendaraan yang disewa:");
            kendaraanDisewa.tampilkanInfo(null, kendaraanDisewa); // Perbaikan: tanpa parameter
            System.out.println("Sewa Sopir: " + (sewaSopir ? "Ya" : "Tidak"));
            if (sewaSopir) {
                System.out.println("Biaya Sopir: Rp" + biayaSopir);
            }
            System.out.println("Tanggal Sewa: " + tanggalSewa);
            if (tanggalKembali != null) {
                System.out.println("Tanggal Kembali: " + tanggalKembali);
                System.out.println("Denda: Rp" + denda);
            } else {
                System.out.println("Belum dikembalikan.");
            }
        } else {
            System.out.println("Belum menyewa kendaraan.");
        }
    }
}

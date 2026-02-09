package pbo;


import java.util.Scanner;
import pbo.Penyewa;


public class Transaksi implements hitungTotal {

    private int lamaSewa;
    private String jaminan;
    private double uangDenda;
    private Penyewa customer;
    private int kendaraanPilihan;
    protected Sopir driver;
    private String tanggalSewa;
    private String tanggalKembali;

    // Setter
    public void setLamaSewa(int lamaSewa) {
        this.lamaSewa = lamaSewa;
    }

    public void setJaminan(String jaminan) {
        this.jaminan = jaminan;
    }

    public void setUangDenda(double uangDenda) {
        this.uangDenda = uangDenda;
    }

    public void setCustomer(Penyewa customer) {
        this.customer = customer;
    }

    public void setKendaraanPilihan(int kendaraanPilihan) {
        this.kendaraanPilihan = kendaraanPilihan;
    }

    public void setDriver(Sopir driver) {
        this.driver = driver;
    }

    public void setTanggalSewa(String tanggalSewa) {
        this.tanggalSewa = tanggalSewa;
    }

    public void setTanggalKembali(String tanggalKembali) {
        this.tanggalKembali = tanggalKembali;
    }

    // Getter
    public int getLamaSewa() {
        return lamaSewa;
    }

    public String getJaminan() {
        return jaminan;
    }

    public double getUangDenda() {
        return uangDenda;
    }

    public Penyewa getCustomer() {
        return customer;
    }

    public int getKendaraanPilihan() {
        return kendaraanPilihan;
    }

    public Sopir getDriver() {
        return driver;
    }

    public String getTanggalSewa() {
        return tanggalSewa;
    }

    public String getTanggalKembali() {
        return tanggalKembali;
    }

    public void prosesPembayaran(Kendaraan kendaraan) {
        Scanner tombol = new Scanner(System.in);

        double totalHarga = this.perhitungan_hasil(kendaraan);
        if (this.driver != null) {
            totalHarga += this.driver.getTarif() * this.lamaSewa;
        }

        System.out.println("\n============= DETAIL TRANSAKSI =============");

        System.out.println("Nama Penyewa\t: " + this.customer.getNamaPenyewa());
        System.out.println("No. Telpon\t: 0" + this.customer.getNoTelponPenyewa());
        System.out.println("Jaminan \t: " + this.jaminan);
        System.out.println("Kendaraan \t: " + kendaraan.getNamaKendaraan());
        System.out.println("Harga per hari\t: Rp" + kendaraan.getHargaSewaPerHari());
        System.out.println("Lama sewa \t: " + this.lamaSewa + " hari");
        System.out.println("Tanggal sewa    : " + this.tanggalSewa);
        System.out.println("Tanggal kembali : " + this.tanggalKembali);

        if (this.driver != null) {
            System.out.println("Sopir \t\t: " + this.driver.getNamaSopir()
                    + " (Tarif\t: Rp" + this.driver.getTarif() + "/hari)");
        }

        System.out.println("Total harga\t: Rp" + totalHarga);

        System.out.print("\nMasukkan jumlah uang: Rp");
        double uangBayar = tombol.nextDouble();
        tombol.nextLine(); // Membersihkan newline

        if (uangBayar >= totalHarga) {
            double kembalian = uangBayar - totalHarga;
            System.out.println("Pembayaran berhasil. Kembalian: Rp" + kembalian);
            System.out.println("Terimaksi sudah menyewa kendaraan di tempat kami...\nJangan lupa di balikan sesuai tanggal sewanya ya\n");
        } else {
            System.out.println("Transaksi anda gagal!");
        }
        System.out.println("===============================================\n");
    }

    @Override
    public double perhitungan_hasil(Kendaraan kendaraan) {
        return (kendaraan.getHargaSewaPerHari() * lamaSewa) + uangDenda;
    }
}

package pbo;

public class Mobil extends Kendaraan {
    protected int jumlahKursi;
    public Mobil(){}
    public Mobil(String merekKendaraan, String namaKendaraan, String warnaKendaraan, 
                boolean jenisTransmisi, int tahunPembuatan, int jumlahKursi) {
        this.merekKendaraan = merekKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.warnaKendaraan = warnaKendaraan;
        this.jenisTransmisi = jenisTransmisi;
        this.tahunPembuatan = tahunPembuatan;
        this.jumlahKursi = jumlahKursi;
    }
    
    // Setter
    public void setJumlahKursi(int jumlahKursi) {
        this.jumlahKursi = jumlahKursi;
    }
    
    // Getter
    public int getJumlahKursi() {
        return jumlahKursi;
    }

    @Override
    public void tampilkanInfo(Kendaraan[] kendaraan, Kendaraan tipe) {
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        System.out.printf("| %-4s | %-10s | %-20s | %-9s | %-19s | %-16s | %-10s | %-14s | %-22s |\n",
                "No.", "Merek", "Nama", "Warna", "Jenis Transmisi", "Tahun Pembuatan", "Plat", "Harga per hari", "Jumlah Kursi");
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        int noMobil = 1;
        for (int i = 0; i < kendaraan.length; i++) {
            if (kendaraan[i] instanceof Mobil) {
                
                Mobil mobil = (Mobil) kendaraan[i];
                System.out.printf("| %-4d | %-10s | %-20s | %-9s | %-19s | %-16d | %-10s | Rp.%-11.0f | %-22d |\n",
                        noMobil,
                        mobil.getMerekKendaraan(),
                        mobil.getNamaKendaraan(),
                        mobil.getWarnaKendaraan(),
                        mobil.JenisTransmisi(),
                        mobil.getTahunPembuatan(),
                        mobil.getPaltKendaraan(),
                        mobil.getHargaSewaPerHari(),
                        mobil.getJumlahKursi());
                noMobil++;
            }
        }
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
    }
}



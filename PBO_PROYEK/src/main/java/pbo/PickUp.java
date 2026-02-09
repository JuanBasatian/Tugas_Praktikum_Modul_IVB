package pbo;

public class PickUp extends Kendaraan {
    protected double kapasitas;
    
    public PickUp(){}
    public PickUp(String merekKendaraan, String namaKendaraan, String warnaKendaraan, 
                 boolean jenisTransmisi, int tahunPembuatan, double kapasitas) {
        this.merekKendaraan = merekKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.warnaKendaraan = warnaKendaraan;
        this.jenisTransmisi = jenisTransmisi;
        this.tahunPembuatan = tahunPembuatan;
        this.kapasitas = kapasitas;
    }
    
    // Setter
    public void setKapasitas(double kapasitas) {
        this.kapasitas = kapasitas;
    }
    
    // Getter
    public double getKapasitas() {
        return kapasitas;
    }
    
    @Override
    public void tampilkanInfo(Kendaraan[] kendaraan, Kendaraan tipe) {
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        System.out.printf("| %-4s | %-10s | %-20s | %-9s | %-19s | %-16s | %-10s | %-14s | %-22s |\n",
                "No.", "Merek", "Nama", "Warna", "Jenis Transmisi", "Tahun Pembuatan", "Plat", "Harga per hari", "Kapasitas(Kg)");
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        int noPickUp = 1;
        for (int i = 0; i < kendaraan.length; i++) {
            if (kendaraan[i] instanceof PickUp) {
                
                PickUp pickup = (PickUp) kendaraan[i];
                System.out.printf("| %-4d | %-10s | %-20s | %-9s | %-19s | %-16d | %-10s | Rp.%-11.0f | %-22.0f |\n",
                        noPickUp,
                        pickup.getMerekKendaraan(),
                        pickup.getNamaKendaraan(),
                        pickup.getWarnaKendaraan(),
                        pickup.JenisTransmisi(),
                        pickup.getTahunPembuatan(),
                        pickup.getPaltKendaraan(),
                        pickup.getHargaSewaPerHari(),
                        pickup.getKapasitas());
                noPickUp++;
            }
        }
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
    }
}
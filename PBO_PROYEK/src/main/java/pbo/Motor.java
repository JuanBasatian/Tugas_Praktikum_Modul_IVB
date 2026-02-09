package pbo;

public class Motor extends Kendaraan {

    protected boolean stater;

    public Motor() {
    }

    public Motor(String merekKendaraan, String namaKendaraan, String warnaKendaraan,
            boolean jenisTransmisi, int tahunPembuatan, boolean stater) {
        this.merekKendaraan = merekKendaraan;
        this.namaKendaraan = namaKendaraan;
        this.warnaKendaraan = warnaKendaraan;
        this.jenisTransmisi = jenisTransmisi;
        this.tahunPembuatan = tahunPembuatan;
        this.stater = stater;
    }

    // Setter
    public void setStater(boolean stater) {
        this.stater = stater;
    }

    // Getter
    public String Stater() {
        if (stater == true) {
            return "Elektrik";
        } else {
            return "Engkol";
        }

    }

    @Override
    public void tampilkanInfo(Kendaraan[] kendaraan, Kendaraan tipe) {
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        System.out.printf("| %-4s | %-10s | %-20s | %-9s | %-19s | %-16s | %-10s | %-14s | %-22s |\n",
                "No.", "Merek", "Nama", "Warna", "Jenis Transmisi", "Tahun Pembuatan", "Plat", "Harga per hari", "Stater");
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");
        int noMotor = 1;
        for (int i = 0; i < kendaraan.length; i++) {
            if (kendaraan[i] instanceof Motor) {

                Motor motor = (Motor) kendaraan[i];
                System.out.printf("| %-4d | %-10s | %-20s | %-9s | %-19s | %-16d | %-10s | Rp.%-11.0f | %-22s |\n",
                        noMotor,
                        motor.getMerekKendaraan(),
                        motor.getNamaKendaraan(),
                        motor.getWarnaKendaraan(),
                        motor.JenisTransmisi(),
                        motor.getTahunPembuatan(),
                        motor.getPaltKendaraan(),
                        motor.getHargaSewaPerHari(),
                        motor.Stater());
                noMotor++;
            }
        }
        System.out.println("|------|------------|----------------------|-----------|---------------------|------------------|------------|----------------|------------------------|");

    }

}

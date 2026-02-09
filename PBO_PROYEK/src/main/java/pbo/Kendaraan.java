package pbo;

public abstract class Kendaraan {

    protected String merekKendaraan;
    protected String namaKendaraan;
    protected String warnaKendaraan;
    protected boolean jenisTransmisi;
    protected int tahunPembuatan;
    private String paltKendaraan;
    private double hargaSewaPerHari;

    // Setter
    public void setMerekKendaraan(String merkKendaraan) {
        this.merekKendaraan = merkKendaraan;
    }

    public void setNamaKendaraan(String namaKendaraan) {
        this.namaKendaraan = namaKendaraan;
    }

    public void setWarnaKendaraan(String warnaKendaraan) {
        this.warnaKendaraan = warnaKendaraan;
    }

    public void setJenisTransmisi(boolean jenisTransmisi) {
        this.jenisTransmisi = jenisTransmisi;
    }

    public void setTahunPembuatan(int tahunPembuatan) {
        this.tahunPembuatan = tahunPembuatan;
    }

    public void setPaltKendaraan(String paltKendaraan) {
        this.paltKendaraan = paltKendaraan;
    }

    public void setHargaSewaPerHari(double hargaSewaPerHari) {
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    //Getter
    public String getMerekKendaraan() {
        return merekKendaraan;
    }

    public String getNamaKendaraan() {
        return namaKendaraan;
    }

    public String getWarnaKendaraan() {
        return warnaKendaraan;
    }

    public String JenisTransmisi() {
        if (jenisTransmisi == true) {
            return "Matic";
        } else {
            return "Manual";
        }
    }

    public int getTahunPembuatan() {
        return tahunPembuatan;
    }

    public String getPaltKendaraan() {
        return paltKendaraan;
    }

    public double getHargaSewaPerHari() {
        return hargaSewaPerHari;
    }

    public abstract void tampilkanInfo(Kendaraan[] kendaraan, Kendaraan tipe);
}

package pbo;

public class Sopir {
    private String namaSopir;
    private String noTelponSopir;
    private int tarif;
    
    // Constructor
    public Sopir(String namaSopir, String noTelponSopir, int tarif) {
        this.namaSopir = namaSopir;
        this.noTelponSopir = noTelponSopir;
        this.tarif = tarif;
    }
    
    // Setter
    public void setNamaSopir(String namaSopir) {
        this.namaSopir = namaSopir;
    }
    
    public void setNoTelponSopir(String noTelponSopir) {
        this.noTelponSopir = noTelponSopir;
    }
    
    public void setTarif(int tarif) {
        this.tarif = tarif;
    }
    
    // Getter
    public String getNamaSopir() {
        return namaSopir;
    }
    
    public String getNoTelponSopir() {
        return noTelponSopir;
    }
    
    public int getTarif() {
        return tarif;
    }
    
    // Method untuk menampilkan info sopir
    public void tampilkanInfo() {
        System.out.printf("| %-20s | %-15s | Rp%-10d |\n", 
                         namaSopir, noTelponSopir, tarif);
    }
}
package pbo;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class MainProyek {

    public static void main(String[] args) {
        Scanner tombol = new Scanner(System.in);
        Kendaraan[] kendaraan = new Kendaraan[13];
        Penyewa penyewa[] = new Penyewa[100];
        Transaksi[] transaksi = new Transaksi[100];
        for (int i = 0; i < transaksi.length; i++) {
            transaksi[i] = new Transaksi();

        }

        String namaPenyewa, alamatPenyewa, tambahanMenu = null, pilihSopir;
        String noTelponPenyewa;
        int pilTipeKendaraan, pilMenuKendaraan, i = 0;

        // Inisialisasi 4 sopir
        Sopir[] daftarSopir = new Sopir[4];
        daftarSopir[0] = new Sopir("Budi Santoso", "08123456789", 100000);
        daftarSopir[1] = new Sopir("Agus Wijaya", "08234567890", 120000);
        daftarSopir[2] = new Sopir("Dewi Lestari", "08345678901", 110000);
        daftarSopir[3] = new Sopir("Rudi Hermawan", "08456789012", 90000);

        //status kendaraan sebagai mobil
        Mobil mobil = new Mobil("Toyota", "Avanza", "Silver", true, 2022, 7);
        mobil.setPaltKendaraan("AB 4567 MK");
        mobil.setHargaSewaPerHari(450000);
        kendaraan[0] = mobil;

        mobil = new Mobil("Honda", "Mobilio", "Biru", false, 2021, 7);
        mobil.setPaltKendaraan("AB 5678 BI");
        mobil.setHargaSewaPerHari(400000);
        kendaraan[1] = mobil;

        mobil = new Mobil("Daihatsu", "Xenia", "Putih", true, 2020, 7);
        mobil.setPaltKendaraan("AB 6789 WS");
        mobil.setHargaSewaPerHari(420000);
        kendaraan[2] = mobil;

        mobil = new Mobil("Suzuki", "Ertiga", "Hitam", false, 2019, 7);
        mobil.setPaltKendaraan("AB 7890 IK");
        mobil.setHargaSewaPerHari(380000);
        kendaraan[3] = mobil;

        mobil = new Mobil("Mitsubishi", "Xpander", "Abu-abu", true, 2023, 7);
        mobil.setPaltKendaraan("AB 1357 JY");
        mobil.setHargaSewaPerHari(500000);
        kendaraan[4] = mobil;

//status kendaraan sebagai motor
        Motor motor = new Motor("Honda", "Vario", "Merah", true, 2022, false);
        motor.setPaltKendaraan("AB 2468 HT");
        motor.setHargaSewaPerHari(150000);
        kendaraan[5] = motor;

        motor = new Motor("Yamaha", "NMAX", "Hitam", true, 2021, true);
        motor.setPaltKendaraan("AB 1256 BG");
        motor.setHargaSewaPerHari(200000);
        kendaraan[6] = motor;

        motor = new Motor("Suzuki", "Satria FU", "Kuning", false, 2020, false);
        motor.setPaltKendaraan("AB 3478 BT");
        motor.setHargaSewaPerHari(120000);
        kendaraan[7] = motor;

        motor = new Motor("Honda", "Beat", "Hijau", true, 2019, false);
        motor.setPaltKendaraan("B 3456 WX");
        motor.setHargaSewaPerHari(100000);
        kendaraan[8] = motor;

        motor = new Motor("Kawasaki", "Ninja", "Hitam", false, 2023, false);
        motor.setPaltKendaraan("AB 9843 NW");
        motor.setHargaSewaPerHari(250000);
        kendaraan[9] = motor;

        //status kendaraan sebagai pickup
        PickUp pickup = new PickUp("Mitsubishi", "L300 Pick Up", "Putih", false, 2020, 1000);
        pickup.setPaltKendaraan("AB 1234 BC");
        pickup.setHargaSewaPerHari(350000);
        kendaraan[10] = pickup;

        pickup = new PickUp("Suzuki", "Carry Pick Up", "Merah", false, 2019, 800);
        pickup.setPaltKendaraan("AB 2345 NJ");
        pickup.setHargaSewaPerHari(300000);
        kendaraan[11] = pickup;

        pickup = new PickUp("Isuzu", "Traga Pick Up", "Hitam", false, 2021, 1200);
        pickup.setPaltKendaraan("AB 3456 HY");
        pickup.setHargaSewaPerHari(400000);
        kendaraan[12] = pickup;

        int pil;

        do {

            System.out.println("1.Menyewa Kendaraan\n2.Keluar");

            System.out.print("Masukkan menu pilihan anda : ");
            pil = tombol.nextInt();

            switch (pil) {
                case 1:
                    tombol.nextLine();
                    System.out.println("=====================Selamat Datang Di Toko Kami=====================");
                    // Input data penyewa
                    System.out.println("\n---------------------------------------------------------------------");
                    System.out.println("Silahkan lengkapi data dibawah ini sebagai penyewa ke-" + (i + 1));
                    System.out.print("Masukkan nama anda\t: ");
                    namaPenyewa = tombol.nextLine();
                    System.out.print("Masukkan alamat anda\t: ");
                    alamatPenyewa = tombol.nextLine();
                    System.out.print("Masukkan no telpon anda\t: ");
                    noTelponPenyewa = tombol.next();
                    tombol.nextLine(); // Membersihkan newline, agar input yg bertipe String tidak terlewatkan/diskip

                    penyewa[i] = new Penyewa(namaPenyewa, alamatPenyewa, noTelponPenyewa);
                    transaksi[i].setCustomer(penyewa[i]);

                    System.out.println("\nData anda tersimpan...");
                    System.out.println("---------------------------------------------------------------------");
                    System.out.println("Proses persewaan untuk data penyewa ke-" + (i + 1));

                    // Pemilihan tipe kendaraan
                    System.out.println("Silahkan pilih tipe kendaraan yang ingin anda sewa");
                    System.out.println("Tipe Kendaraan : \n1.Mobil\n2.Motor\n3.Pick Up");
                    System.out.print("Masukkan tipe pilihan anda : ");
                    pilTipeKendaraan = tombol.nextInt();
                    tombol.nextLine(); // Membersihkan newline

                    // Variabel untuk menyimpan indeks kendaraan yang dipilih
                    int indexKendaraanDipilih = -1;

                    // Menampilkan daftar kendaraan berdasarkan tipe
                    if (pilTipeKendaraan == 1) {
                        System.out.println("\n--- MOBIL ---");
                        new Mobil().tampilkanInfo(kendaraan, null);

                        // Menentukan range indeks untuk mobil (0-4)
                        System.out.print("Masukkan nomor mobil pilihan anda : ");
                        int pilihan = tombol.nextInt();
                        tombol.nextLine(); // Membersihkan newline
                        indexKendaraanDipilih = pilihan - 1;
                    } else if (pilTipeKendaraan == 2) {
                        System.out.println("\n--- MOTOR ---");
                        new Motor().tampilkanInfo(kendaraan, null);

                        // Menentukan range indeks untuk motor (5-9)
                        System.out.print("Masukkan nomor motor pilihan anda : ");
                        int pilihan = tombol.nextInt();
                        tombol.nextLine(); // Membersihkan newline
                        indexKendaraanDipilih = 5 + (pilihan - 1);
                    } else if (pilTipeKendaraan == 3) {
                        System.out.println("\n--- PICK UP ---");
                        new PickUp().tampilkanInfo(kendaraan, null);

                        // Menentukan range indeks untuk pick up (10-12)
                        System.out.print("Masukkan nomor pick up pilihan anda : ");
                        int pilihan = tombol.nextInt();
                        tombol.nextLine(); // Membersihkan newline
                        indexKendaraanDipilih = 10 + (pilihan - 1);
                    } else {
                        System.out.println("Menu yang anda pilih tidak sesuai...");
                        continue; // Lewati iterasi ini jika pilihan tidak valid
                    }

                    // Validasi indeks kendaraan
                    if (indexKendaraanDipilih < 0 || indexKendaraanDipilih >= kendaraan.length) {
                        System.out.println("Pilihan kendaraan tidak valid!");
                        continue;
                    }

                    // Pilihan sopir
                    System.out.print("Apakah anda ingin menyewa sopir (ya/tidak)? : ");
                    pilihSopir = tombol.nextLine();

                    if (pilihSopir.equalsIgnoreCase("ya")) {
                        System.out.println("\nDaftar Sopir Tersedia:");
                        System.out.println("|----------------------|-----------------|-------------|");
                        System.out.printf("| %-20s | %-15s | %-11s |\n", "Nama Sopir", "No Telpon", "Tarif/hari");
                        System.out.println("|----------------------|-----------------|-------------|");

                        for (int j = 0; j < daftarSopir.length; j++) {
                            System.out.print("| " + (j + 1) + ". ");
                            daftarSopir[j].tampilkanInfo();
                        }
                        System.out.println("|----------------------|-----------------|-------------|");

                        System.out.print("Pilih sopir (1-4): ");
                        int pilihanSopir = tombol.nextInt();
                        tombol.nextLine(); // Membersihkan newline

                        if (pilihanSopir >= 1 && pilihanSopir <= 4) {
                            transaksi[i].setDriver(daftarSopir[pilihanSopir - 1]);
                            System.out.println("Sopir " + daftarSopir[pilihanSopir - 1].getNamaSopir()
                                    + " dipilih dengan tarif Rp" + daftarSopir[pilihanSopir - 1].getTarif() + "/hari");
                        } else {
                            System.out.println("Pilihan tidak valid, tidak menggunakan sopir");
                        }
                    } else {
                        System.out.println("Tidak menggunakan sopir");
                    }

                    // Input lama sewa dan tanggal
                    System.out.print("Masukkan berapa lama ingin menyewa kendaraan tersebut : ");
                    int lamaSewa = tombol.nextInt();
                    tombol.nextLine(); // Membersihkan newline
                    transaksi[i].setLamaSewa(lamaSewa);

                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

                    try {
                        // Input tanggal pinjam dari user
                        System.out.print("Masukkan tanggal pinjam (format dd-MM-yyyy): ");
                        String inputTanggal = tombol.nextLine();
                        Date tanggalPinjam = sdf.parse(inputTanggal);

                        // Gunakan Calendar untuk penambahan hari
                        Calendar calendar = Calendar.getInstance();
                        calendar.setTime(tanggalPinjam);
                        calendar.add(Calendar.DAY_OF_MONTH, lamaSewa);

                        // Tanggal kembali
                        Date tanggalKembali = calendar.getTime();

                        transaksi[i].setTanggalSewa(sdf.format(tanggalPinjam));
                        transaksi[i].setTanggalKembali(sdf.format(tanggalKembali));

                    } catch (Exception e) {
                        System.out.println("Input tidak valid. Pastikan format tanggal benar (dd-MM-yyyy).");
                    }

                    transaksi[i].setJaminan("KTP");

                    // Proses pembayaran dengan kendaraan yang dipilih
                    Kendaraan kendaraanDipilih = kendaraan[indexKendaraanDipilih];
                    transaksi[i].prosesPembayaran(kendaraanDipilih);
                    i++;
                    break;
                case 2:
                    break;
                default:
                    System.out.println("\nMenu yang Anda pilih tidak sesuai dengan opsi yang ditawarkan,\nsilahkan masukkan ulang dengan benar!\n\n");
                    break;
            }

        } while (pil != 2);

    }
}

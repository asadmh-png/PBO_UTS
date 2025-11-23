package uts;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Properti> listProperti = new ArrayList<>();
    private static ArrayList<Penyewa> listPenyewa = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Data dummy untuk testing
        inisialisasiData();
        
        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    tampilkanData();
                    break;
                case 3:
                    cariData();
                    break;
                case 4:
                    ubahData();
                    break;
                case 5:
                    cekStatusData();
                    break;
                case 6:
                    System.out.println("Terima kasih telah menggunakan aplikasi!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 6);
    }
    
    private static void inisialisasiData() {
        // Data dummy KamarKos
        KamarKos kos1 = new KamarKos("KOS001"," Jl. Merdeka No. 12", 1000000, true, 101, "AC, Kamar Mandi Dalam", 20);
        KamarKos kos2 = new KamarKos("KOS002", "Jl. Sudirman No. 45", 12.0000, false, 102, "Kipas Angin, Kamar Mandi Luar", 15);
        
        // Data dummy Kontrakan
        Kontrakan kontrakan1 = new Kontrakan("KON001", "Jl. Gatot Subroto No. 67", 3000000, true, 3, true, 2);
        Kontrakan kontrakan2 = new Kontrakan("KON002", "Jl. Thamrin No. 89", 2500000, false, 2, false, 1);
        
        listProperti.add(kos1);
        listProperti.add(kos2);
        listProperti.add(kontrakan1);
        listProperti.add(kontrakan2);

        // Data dummy Penyewa
        Penyewa penyewa1 = new Penyewa("P001", "Budi Santoso", "081234567890", kos1);
        listPenyewa.add(penyewa1);
    }

    private static void tampilkanMenu() {
        System.out.println("\n=== APLIKASI MANAJEMEN PROPERTI DAN KOS ===");
        System.out.println("1. Tambah Data");
        System.out.println("2. Tampilkan Data");
        System.out.println("3. Cari Data");
        System.out.println("4. Ubah Data");
        System.out.println("5. Cek Status Data");
        System.out.println("6. Keluar");
    }

    private static void tambahData() {
        System.out.println("\n=== TAMBAH DATA ===");
        System.out.println("1. Tambah Kamar Kos");
        System.out.println("2. Tambah Kontrakan");
        System.out.println("3. Tambah Penyewa");
        System.out.print("Pilih jenis data: ");
        int jenis = scanner.nextInt();
        scanner.nextLine();

        switch (jenis) {
            case 1:
                tambahKamarKos();
                break;
            case 2:
                tambahKontrakan();
                break;
            case 3:
                tambahPenyewa();
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }

    private static void tambahKamarKos() {
        System.out.print("Kode: ");
        String kode = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        System.out.print("Status (1=Terisi, 0=Kosong): ");
        boolean status = scanner.nextInt() == 1;
        System.out.print("Nomor Kamar: ");
        int nomorKamar = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Fasilitas: ");
        String fasilitas = scanner.nextLine();
        System.out.print("Ukuran (m²): ");
        double ukuran = scanner.nextDouble();

        KamarKos kamarKos = new KamarKos(kode, alamat, harga, status, nomorKamar, fasilitas, ukuran);
        listProperti.add(kamarKos);
        System.out.println("Kamar kos berhasil ditambahkan!");
    }

    private static void tambahKontrakan() {
        System.out.print("Kode: ");
        String kode = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        System.out.print("Status (1=Terisi, 0=Kosong): ");
        boolean status = scanner.nextInt() == 1;
        System.out.print("Jumlah Kamar: ");
        int jumlahKamar = scanner.nextInt();
        System.out.print("Ada Garasi (1=Ya, 0=Tidak): ");
        boolean adaGarasi = scanner.nextInt() == 1;
        System.out.print("Jumlah Lantai: ");
        int lantai = scanner.nextInt();

        Kontrakan kontrakan = new Kontrakan(kode, alamat, harga, status, jumlahKamar, adaGarasi, lantai);
        listProperti.add(kontrakan);
        System.out.println("Kontrakan berhasil ditambahkan!");
    }

    private static void tambahPenyewa() {
        System.out.print("ID Penyewa: ");
        String id = scanner.nextLine();
        System.out.print("Nama: ");
        String nama = scanner.nextLine();
        System.out.print("No Telepon: ");
        String noTelepon = scanner.nextLine();

        // Tampilkan kamar kos yang tersedia
        System.out.println("\nKamar Kos Tersedia:");
        int index = 1;
        ArrayList<KamarKos> kamarTersedia = new ArrayList<>();
        for (Properti prop : listProperti) {
            if (prop instanceof KamarKos && !prop.isStatus()) {
                KamarKos kos = (KamarKos) prop;
                System.out.println(index + ". " + kos.getKode() + " - Kamar " + kos.getNomorKamar());
                kamarTersedia.add(kos);
                index++;
            }
        }

        if (kamarTersedia.isEmpty()) {
            System.out.println("Tidak ada kamar kos tersedia!");
            return;
        }

        System.out.print("Pilih kamar (nomor): ");
        int pilihKamar = scanner.nextInt() - 1;
        
        if (pilihKamar >= 0 && pilihKamar < kamarTersedia.size()) {
            KamarKos kamarDipilih = kamarTersedia.get(pilihKamar);
            Penyewa penyewa = new Penyewa(id, nama, noTelepon, kamarDipilih);
            listPenyewa.add(penyewa);
            kamarDipilih.setStatus(true); // Update status kamar menjadi terisi
            System.out.println("Penyewa berhasil ditambahkan!");
        } else {
            System.out.println("Pilihan kamar tidak valid!");
        }
    }

    private static void tampilkanData() {
        System.out.println("\n=== TAMPILKAN DATA ===");
        System.out.println("1. Tampilkan Semua Properti");
        System.out.println("2. Tampilkan Kamar Kos");
        System.out.println("3. Tampilkan Kontrakan");
        System.out.println("4. Tampilkan Penyewa");
        System.out.print("Pilih: ");
        int pilih = scanner.nextInt();

        switch (pilih) {
            case 1:
                tampilkanSemuaProperti();
                break;
            case 2:
                tampilkanKamarKos();
                break;
            case 3:
                tampilkanKontrakan();
                break;
            case 4:
                tampilkanPenyewa();
                break;
            default:
                System.out.println("Pilihan tidak valid!");
        }
    }

    private static void tampilkanSemuaProperti() {
        System.out.println("\n=== SEMUA PROPERTI ===");
        for (Properti prop : listProperti) {
            prop.displayInfo();
        }
    }

    private static void tampilkanKamarKos() {
        System.out.println("\n=== KAMAR KOS ===");
        for (Properti prop : listProperti) {
            if (prop instanceof KamarKos) {
                prop.displayInfo();
            }
        }
    }

    private static void tampilkanKontrakan() {
        System.out.println("\n=== KONTRAKAN ===");
        for (Properti prop : listProperti) {
            if (prop instanceof Kontrakan) {
                prop.displayInfo();
            }
        }
    }

    private static void tampilkanPenyewa() {
        System.out.println("\n=== DATA PENYEWA ===");
        for (Penyewa penyewa : listPenyewa) {
            penyewa.displayInfo();
        }
    }

    private static void cariData() {
        System.out.println("\n=== CARI DATA ===");
        System.out.print("Masukkan kode atau nama: ");
        String keyword = scanner.nextLine().toLowerCase();

        System.out.println("\nHasil Pencarian:");
        boolean found = false;

        // Cari di properti
        for (Properti prop : listProperti) {
            if (prop.getKode().toLowerCase().contains(keyword) || 
                prop.getAlamat().toLowerCase().contains(keyword)) {
                prop.displayInfo();
                found = true;
            }
        }

        // Cari di penyewa
        for (Penyewa penyewa : listPenyewa) {
            if (penyewa.getNama().toLowerCase().contains(keyword) || 
                penyewa.getIdPenyewa().toLowerCase().contains(keyword)) {
                penyewa.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Data tidak ditemukan!");
        }
    }

    private static void ubahData() {
        System.out.println("\n=== UBAH DATA ===");
        System.out.print("Masukkan kode properti yang akan diubah: ");
        String kode = scanner.nextLine();

        for (Properti prop : listProperti) {
            if (prop.getKode().equalsIgnoreCase(kode)) {
                System.out.print("Harga baru: ");
                double hargaBaru = scanner.nextDouble();
                System.out.print("Status baru (1=Terisi, 0=Kosong): ");
                boolean statusBaru = scanner.nextInt() == 1;

                prop.setHarga(hargaBaru);
                prop.setStatus(statusBaru);
                System.out.println("Data berhasil diubah!");
                return;
            }
        }
        System.out.println("Kode properti tidak ditemukan!");
    }

    private static void cekStatusData() {
        System.out.println("\n=== CEK STATUS DATA ===");
        
        int totalProperti = listProperti.size();
        int totalKos = 0;
        int totalKontrakan = 0;
        int terisi = 0;
        int kosong = 0;

        for (Properti prop : listProperti) {
            if (prop instanceof KamarKos) {
                totalKos++;
            } else if (prop instanceof Kontrakan) {
                totalKontrakan++;
            }
            
            if (prop.isStatus()) {
                terisi++;
            } else {
                kosong++;
            }
        }

        System.out.println("Total Properti: " + totalProperti);
        System.out.println("Kamar Kos: " + totalKos);
        System.out.println("Kontrakan: " + totalKontrakan);
        System.out.println("Terisi: " + terisi);
        System.out.println("Kosong: " + kosong);
        System.out.println("Total Penyewa: " + listPenyewa.size());
        
        double persentaseTerisi = (double) terisi / totalProperti * 100;
        System.out.println("Tingkat Okupansi: " + String.format("%.2f", persentaseTerisi) + "%");
    }
}
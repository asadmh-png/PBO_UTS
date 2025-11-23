package uts;

public class KamarKos extends Properti{
    private int nomorKamar;
    private String fasilitas;
    private double ukuran;

    // Constructor berparameter
    public KamarKos(String kode, String alamat, double harga, boolean status, 
                   int nomorKamar, String fasilitas, double ukuran) {
        super(kode, alamat, harga, status);
        this.nomorKamar = nomorKamar;
        this.fasilitas = fasilitas;
        this.ukuran = ukuran;
    }

    // Getter dan Setter
    public int getNomorKamar() {
        return nomorKamar;
    }
    public String getFasilitas() {
        return fasilitas;
    }
    public double getUkuran() {
        return ukuran;
    }
    // Method tambahan 1
    public boolean isKamarAC() {
        return fasilitas.toLowerCase().contains("ac");
    }
    // Method tambahan 2
    public double hitungHargaPerMeter() {
        return getHarga() / ukuran;
    }

    public void setNomorKamar(int nomorKamar) {
        this.nomorKamar = nomorKamar;
    }
    public void setFasilitas(String fasilitas) {
        this.fasilitas = fasilitas;
    }
    public void setUkuran(double ukuran) {
        this.ukuran = ukuran;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Nomor Kamar: " + nomorKamar);
        System.out.println("Fasilitas: " + fasilitas);
        System.out.println("Ukuran: " + ukuran + " m²");
        System.out.println("Harga per meter: Rp " + hitungHargaPerMeter());
        System.out.println("Kamar AC: " + (isKamarAC() ? "Ya" : "Tidak"));
        System.out.println("------------------------");
    }
}
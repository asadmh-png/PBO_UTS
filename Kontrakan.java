package uts;

public class Kontrakan extends Properti{
    private int jumlahKamar;
    private boolean adaGarasi;
    private int lantai;

    // Constructor berparameter
    public Kontrakan(String kode, String alamat, double harga, boolean status,
                    int jumlahKamar, boolean adaGarasi, int lantai) {
        super(kode, alamat, harga, status);
        this.jumlahKamar = jumlahKamar;
        this.adaGarasi = adaGarasi;
        this.lantai = lantai;
    }

    // Getter dan Setter
    public int getJumlahKamar() {
        return jumlahKamar;
    }
    public boolean isAdaGarasi() {
        return adaGarasi;
    }
    public int getLantai() {
        return lantai;
    }

    // Method tambahan 1
    public double hitungHargaPerKamar() {
        return getHarga() / jumlahKamar;
    }
    // Method tambahan 2
    public String getTipeKontrakan() {
        if (jumlahKamar <= 2) {
            return "Kecil";
        } else if (jumlahKamar <= 4) {
            return "Sedang";
        } else {
            return "Besar";
        }
    }

    public void setJumlahKamar(int jumlahKamar) {
        this.jumlahKamar = jumlahKamar;
    }
    public void setAdaGarasi(boolean adaGarasi) {
        this.adaGarasi = adaGarasi;
    }
    public void setLantai(int lantai) {
        this.lantai = lantai;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Jumlah Kamar: " + jumlahKamar);
        System.out.println("Garasi: " + (adaGarasi ? "Ada" : "Tidak Ada"));
        System.out.println("Lantai: " + lantai);
        System.out.println("Harga per kamar: Rp " + hitungHargaPerKamar());
        System.out.println("Tipe Kontrakan: " + getTipeKontrakan());
        System.out.println("------------------------");
    }
}

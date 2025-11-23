package uts;

public class Properti {
    private String kode;
    private String alamat;
    private double harga;
    private boolean status;

      // Constructor berparameter
    public Properti(String kode, String alamat, double harga, boolean status) {
        this.kode = kode;
        this.alamat = alamat;
        this.harga = harga;
        this.status = status;
    }
    public String getKode() {
        return kode;
    }
    public String getAlamat() {
        return alamat;
    }
    public double getHarga() {
        return harga;
    }
    public boolean isStatus() {
        return status;
    }
    // Method tambahan 1
    public String getStatusText() {
        return status ? "Terisi" : "Kosong";
    }

    public void setKode(String kode) {
        this.kode = kode;
    }
    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
    public void setHarga(double harga) {
        this.harga = harga;
    }
    public void setStatus(boolean status) {
        this.status = status;
    }
    // Method tambahan 2
    public void naikkanHarga(double persentase) {
        this.harga += this.harga * (persentase / 100);
    }

    //Display info
    public void displayInfo() {
        System.out.println("Kode: " + kode);
        System.out.println("Alamat: " + alamat);
        System.out.println("Harga: Rp " + harga);
        System.out.println("Status: " + getStatusText());
    }

}

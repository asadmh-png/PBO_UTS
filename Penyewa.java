package uts;

public class Penyewa {
    private String idPenyewa;
    private String nama;
    private String noTelepon;
    private KamarKos kamarKos; // Association dengan KamarKos

    // Constructor berparameter
    public Penyewa(String idPenyewa, String nama, String noTelepon, KamarKos kamarKos) {
        this.idPenyewa = idPenyewa;
        this.nama = nama;
        this.noTelepon = noTelepon;
        this.kamarKos = kamarKos;
    }
    
    // Getter dan Setter
    public String getIdPenyewa() {
        return idPenyewa;
    }
    public String getNama() {
        return nama;
    }
    public String getNoTelepon() {
        return noTelepon;
    }
    public KamarKos getKamarKos() {
        return kamarKos;
    }
    
    // Method tambahan 1
    public String getInfoKamar() {
        if (kamarKos != null) {
            return "Kamar " + kamarKos.getNomorKamar() + " - " + kamarKos.getAlamat();
        }
        return "Tidak ada kamar";
    }

    public void setIdPenyewa(String idPenyewa) {
        this.idPenyewa = idPenyewa;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public void setNoTelepon(String noTelepon) {
        this.noTelepon = noTelepon;
    }
    public void setKamarKos(KamarKos kamarKos) {
        this.kamarKos = kamarKos;
    }

    // Method tambahan 2
    public boolean verifikasiData() {
        return nama != null && !nama.isEmpty() && 
               noTelepon != null && noTelepon.length() >= 10;
    }

    public void displayInfo() {
        System.out.println("ID Penyewa: " + idPenyewa);
        System.out.println("Nama: " + nama);
        System.out.println("No Telepon: " + noTelepon);
        System.out.println("Kamar: " + getInfoKamar());
        System.out.println("Data Valid: " + (verifikasiData() ? "Ya" : "Tidak"));
        System.out.println("------------------------");
    }
}

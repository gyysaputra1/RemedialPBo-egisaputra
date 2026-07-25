package model;

public class Pasien extends Person {
    private String noTelp;
    private String alamat;

    public Pasien(String id, String nama, String noTelp, String alamat) {
        super(id, nama);
        this.noTelp = noTelp;
        this.alamat = alamat;
    }

    public String getNoTelp() { return noTelp; }
    public void setNoTelp(String noTelp) { this.noTelp = noTelp; }

    public String getAlamat() { return alamat; }
    public void setAlamat(String alamat) { this.alamat = alamat; }

    @Override
    public String getRole() {
        return "Pasien";
    }

    @Override
    public String getInfo() {
        return "Pasien: " + getNama().toUpperCase() + " | Telp: " + noTelp;
    }
}
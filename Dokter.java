package model;

public class Dokter extends Person {
    private String spesialis;
    private double tarif;

    public Dokter(String id, String nama, String spesialis, double tarif) {
        super(id, nama);
        this.spesialis = spesialis;
        this.tarif = tarif;
    }

    public String getSpesialis() {
        return spesialis;
    }

    public double getTarif() {
        return tarif;
    }

    @Override
    public String getRole() {
        return "Dokter";
    }

    @Override
    public String getInfo() {
        return "Dokter: " + getNama() + " | Spesialis: " + spesialis + " | Tarif: Rp" + tarif;
    }
}
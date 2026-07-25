package model;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class Transaksi implements CetakLaporan {
    private String idTransaksi;
    private Pasien pasien;
    private Dokter dokter;
    private double totalBiaya;
    private String tanggal;

    public Transaksi(String idTransaksi, Pasien pasien, Dokter dokter, double totalBiaya, String tanggal) {
        this.idTransaksi = idTransaksi;
        this.pasien = pasien;
        this.dokter = dokter;
        this.totalBiaya = totalBiaya;
        this.tanggal = tanggal;
    }

    public String getIdTransaksi() { return idTransaksi; }
    public double getTotalBiaya() { return totalBiaya; }

    @Override
    public void eksporKeFile(String pathFile) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(pathFile, true))) {
            writer.println("=== STRUK TRANSAKSI KLINIK ===");
            writer.println("ID Transaksi : " + idTransaksi);
            writer.println(pasien.getInfo());
            writer.println(dokter.getInfo());
            writer.println("Total Biaya  : Rp " + String.format("%.2f", totalBiaya));
            writer.println("Tanggal      : " + tanggal);
            writer.println("==============================\n");
        }
    }
}
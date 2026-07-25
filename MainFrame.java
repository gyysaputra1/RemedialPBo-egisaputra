package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        setTitle("Sistem Informasi Klinik - Menu Utama");
        setSize(500, 420);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JLabel lblHeader = new JLabel("SISTEM INFORMASI KLINIK SEHAT", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblHeader.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        add(lblHeader, BorderLayout.NORTH);

        JPanel panelMenu = new JPanel(new GridLayout(4, 1, 10, 10));
        panelMenu.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));

        JButton btnPasien = new JButton("Form Data Pasien (Master)");
        JButton btnDokter = new JButton("Form Data Dokter (Master)");
        JButton btnTransaksi = new JButton("Form Transaksi Pembayaran");
        JButton btnLogout = new JButton("Logout / Keluar");

        panelMenu.add(btnPasien);
        panelMenu.add(btnDokter);
        panelMenu.add(btnTransaksi);
        panelMenu.add(btnLogout);

        add(panelMenu, BorderLayout.CENTER);

        // Event Handling
        btnPasien.addActionListener(e -> new FormPasien().setVisible(true));
        btnDokter.addActionListener(e -> new FormDokter().setVisible(true));
        btnTransaksi.addActionListener(e -> new FormTransaksi().setVisible(true));
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
    }
}
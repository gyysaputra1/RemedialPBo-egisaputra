package view;

import config.Database;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Pasien;

public class FormPasien extends JFrame {
    private JTextField txtId = new JTextField();
    private JTextField txtNama = new JTextField();
    private JTextField txtTelp = new JTextField();
    private JTextField txtAlamat = new JTextField();
    private JTextField txtCari = new JTextField();
    private JTable table = new JTable();
    private DefaultTableModel model = new DefaultTableModel(new String[]{"ID Pasien", "Nama", "No Telp", "Alamat"}, 0);

    public FormPasien() {
        setTitle("Master Data Pasien");
        setSize(650, 450);
        setLocationRelativeTo(null);

        JPanel pnlInput = new JPanel(new GridLayout(4, 2, 5, 5));
        pnlInput.add(new JLabel("ID Pasien:")); pnlInput.add(txtId);
        pnlInput.add(new JLabel("Nama Pasien:")); pnlInput.add(txtNama);
        pnlInput.add(new JLabel("No. Telp:")); pnlInput.add(txtTelp);
        pnlInput.add(new JLabel("Alamat:")); pnlInput.add(txtAlamat);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnHapus = new JButton("Hapus");
        JButton btnCari = new JButton("Cari");

        JPanel pnlTop = new JPanel(new BorderLayout());
        pnlTop.add(pnlInput, BorderLayout.CENTER);

        JPanel pnlAction = new JPanel(new FlowLayout());
        pnlAction.add(btnSimpan);
        pnlAction.add(btnHapus);
        pnlAction.add(new JLabel("Cari Nama:"));
        pnlAction.add(txtCari);
        txtCari.setPreferredSize(new Dimension(100, 25));
        pnlAction.add(btnCari);

        pnlTop.add(pnlAction, BorderLayout.SOUTH);

        table.setModel(model);
        add(pnlTop, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadData("");

        btnSimpan.addActionListener(e -> simpanData());
        btnHapus.addActionListener(e -> hapusData());
        btnCari.addActionListener(e -> loadData(txtCari.getText().trim()));
    }

    private void loadData(String keyword) {
        model.setRowCount(0);
        List<Pasien> listPasien = new ArrayList<>();

        String sql = "SELECT * FROM pasien";
        if (!keyword.isEmpty()) {
            sql += " WHERE LOWER(nama) LIKE LOWER(?)";
        }

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            if (!keyword.isEmpty()) {
                ps.setString(1, "%" + keyword + "%");
            }

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Pasien p = new Pasien(
                    rs.getString("id_pasien"),
                    rs.getString("nama"),
                    rs.getString("no_telp"),
                    rs.getString("alamat")
                );
                listPasien.add(p);
            }

            for (Pasien p : listPasien) {
                model.addRow(new Object[]{p.getId(), p.getNama().toUpperCase(), p.getNoTelp(), p.getAlamat()});
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    private void simpanData() {
        if (txtId.getText().isEmpty() || txtNama.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID dan Nama Wajib Diisi!");
            return;
        }

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement("INSERT INTO pasien VALUES(?, ?, ?, ?) ON DUPLICATE KEY UPDATE nama=?, no_telp=?, alamat=?")) {
            ps.setString(1, txtId.getText().trim());
            ps.setString(2, txtNama.getText().trim());
            ps.setString(3, txtTelp.getText().trim());
            ps.setString(4, txtAlamat.getText().trim());
            ps.setString(5, txtNama.getText().trim());
            ps.setString(6, txtTelp.getText().trim());
            ps.setString(7, txtAlamat.getText().trim());

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Berhasil Disimpan!");
            loadData("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void hapusData() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih baris yang akan dihapus!");
            return;
        }

        String id = model.getValueAt(selectedRow, 0).toString();
        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement("DELETE FROM pasien WHERE id_pasien=?")) {
            ps.setString(1, id);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Data Berhasil Dihapus!");
            loadData("");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal Menghapus Data: " + ex.getMessage());
        }
    }
}
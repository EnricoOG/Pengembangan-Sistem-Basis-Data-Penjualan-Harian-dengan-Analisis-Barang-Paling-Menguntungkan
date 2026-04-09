import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.*;

public class BarangFrame extends JFrame {

    JTextField txtNama, txtBeli, txtJual, txtStok;
    JTable table;
    DefaultTableModel model;

    public BarangFrame() {
        setTitle("Data Barang");
        setSize(700, 400);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("DATA BARANG");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(270, 10, 200, 30);
        add(title);

        txtNama = new JTextField(); txtNama.setBounds(20, 60, 200, 25); add(txtNama);
        txtBeli = new JTextField(); txtBeli.setBounds(20, 90, 200, 25); add(txtBeli);
        txtJual = new JTextField(); txtJual.setBounds(20, 120, 200, 25); add(txtJual);
        txtStok = new JTextField(); txtStok.setBounds(20, 150, 200, 25); add(txtStok);

        JButton btnTambah = new JButton("Tambah");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnEdit = new JButton("Edit");
        JButton btnHapus = new JButton("Hapus");
        JButton btnKembali = new JButton("Kembali");

        JButton[] btns = {btnTambah, btnRefresh, btnEdit, btnHapus, btnKembali};

        int y = 190;
        for (JButton b : btns) {
            b.setBounds(20, y, 200, 30);
            b.setBackground(new Color(0, 123, 255));
            b.setForeground(Color.WHITE);
            b.setFocusPainted(false);
            add(b);
            y += 35;
        }

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Nama");
        model.addColumn("Harga Jual");
        model.addColumn("Stok");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(250, 60, 400, 250);
        add(sp);

        tampilData();

        btnTambah.addActionListener(e -> tambah());
        btnRefresh.addActionListener(e -> tampilData());
        btnEdit.addActionListener(e -> edit());
        btnHapus.addActionListener(e -> hapus());

        btnKembali.addActionListener(e -> {
            new MenuFrame();
            dispose();
        });

        setVisible(true);
    }

    private void tampilData() {
        try {
            model.setRowCount(0);
            Connection c = Koneksi.getKoneksi();
            ResultSet rs = c.createStatement().executeQuery("SELECT * FROM barang");

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id_barang"),
                        rs.getString("nama_barang"),
                        rs.getInt("harga_jual"),
                        rs.getInt("stok")
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void tambah() {
        try {
            Connection c = Koneksi.getKoneksi();
            PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO barang (nama_barang, harga_beli, harga_jual, stok) VALUES (?, ?, ?, ?)");

            ps.setString(1, txtNama.getText());
            ps.setInt(2, Integer.parseInt(txtBeli.getText()));
            ps.setInt(3, Integer.parseInt(txtJual.getText()));
            ps.setInt(4, Integer.parseInt(txtStok.getText()));

            ps.executeUpdate();
            tampilData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void edit() {
        try {
            int row = table.getSelectedRow();
            int id = (int) model.getValueAt(row, 0);

            Connection c = Koneksi.getKoneksi();
            PreparedStatement ps = c.prepareStatement(
                    "UPDATE barang SET nama_barang=?, harga_jual=?, stok=? WHERE id_barang=?");

            ps.setString(1, txtNama.getText());
            ps.setInt(2, Integer.parseInt(txtJual.getText()));
            ps.setInt(3, Integer.parseInt(txtStok.getText()));
            ps.setInt(4, id);

            ps.executeUpdate();
            tampilData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void hapus() {
        try {
            int row = table.getSelectedRow();
            int id = (int) model.getValueAt(row, 0);

            Connection c = Koneksi.getKoneksi();
            PreparedStatement ps = c.prepareStatement("DELETE FROM barang WHERE id_barang=?");
            ps.setInt(1, id);
            ps.executeUpdate();

            tampilData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
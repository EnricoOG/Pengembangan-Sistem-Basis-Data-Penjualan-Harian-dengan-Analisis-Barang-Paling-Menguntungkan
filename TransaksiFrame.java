import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class TransaksiFrame extends JFrame {

    JTextField txtIdPelanggan, txtIdBarang, txtJumlah;

    public TransaksiFrame() {
        setTitle("Transaksi");
        setSize(350, 320);
        setLayout(null);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(245, 245, 245));

        JLabel title = new JLabel("TRANSAKSI");
        title.setFont(new Font("Segoe UI", Font.BOLD, 18));
        title.setBounds(110, 10, 200, 30);
        add(title);

        JLabel l0 = new JLabel("ID Pelanggan");
        l0.setBounds(30, 60, 100, 25);
        add(l0);

        txtIdPelanggan = new JTextField();
        txtIdPelanggan.setBounds(140, 60, 150, 25);
        add(txtIdPelanggan);

        JLabel l1 = new JLabel("ID Barang");
        l1.setBounds(30, 100, 100, 25);
        add(l1);

        txtIdBarang = new JTextField();
        txtIdBarang.setBounds(140, 100, 150, 25);
        add(txtIdBarang);

        JLabel l2 = new JLabel("Jumlah");
        l2.setBounds(30, 140, 100, 25);
        add(l2);

        txtJumlah = new JTextField();
        txtJumlah.setBounds(140, 140, 150, 25);
        add(txtJumlah);

        JButton btnSimpan = new JButton("Simpan");
        JButton btnKembali = new JButton("Kembali");

        btnSimpan.setBounds(100, 190, 150, 30);
        btnKembali.setBounds(100, 230, 150, 30);

        btnSimpan.setBackground(new Color(40, 167, 69));
        btnSimpan.setForeground(Color.WHITE);

        btnKembali.setBackground(Color.GRAY);
        btnKembali.setForeground(Color.WHITE);

        add(btnSimpan);
        add(btnKembali);

        // 🔥 EVENT SIMPAN (INI YANG TADI HILANG)
        btnSimpan.addActionListener(e -> simpanTransaksi());

        btnKembali.addActionListener(e -> {
            new MenuFrame();
            dispose();
        });

        setVisible(true);
    }

    private void simpanTransaksi() {
        try {
            if (txtIdPelanggan.getText().isEmpty() ||
                txtIdBarang.getText().isEmpty() ||
                txtJumlah.getText().isEmpty()) {

                JOptionPane.showMessageDialog(null, "Semua field harus diisi!");
                return;
            }

            int idPelanggan = Integer.parseInt(txtIdPelanggan.getText());
            int idBarang = Integer.parseInt(txtIdBarang.getText());
            int jumlah = Integer.parseInt(txtJumlah.getText());

            Connection conn = Koneksi.getKoneksi();

            // 🔥 CEK PELANGGAN
            PreparedStatement cekP = conn.prepareStatement("SELECT * FROM pelanggan WHERE id_pelanggan=?");
            cekP.setInt(1, idPelanggan);
            if (!cekP.executeQuery().next()) {
                JOptionPane.showMessageDialog(null, "ID Pelanggan tidak ada!");
                return;
            }

            // 🔥 CEK BARANG
            PreparedStatement cekB = conn.prepareStatement("SELECT * FROM barang WHERE id_barang=?");
            cekB.setInt(1, idBarang);
            if (!cekB.executeQuery().next()) {
                JOptionPane.showMessageDialog(null, "ID Barang tidak ada!");
                return;
            }

            // 🔥 INSERT TRANSAKSI
            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO transaksi (id_pelanggan, tanggal, total_harga) VALUES (?, NOW(), 0)",
                    Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, idPelanggan);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int idTransaksi = 0;
            if (rs.next()) idTransaksi = rs.getInt(1);

            // 🔥 AMBIL HARGA
            PreparedStatement psBarang = conn.prepareStatement(
                    "SELECT harga_jual FROM barang WHERE id_barang=?");
            psBarang.setInt(1, idBarang);
            ResultSet rsBarang = psBarang.executeQuery();

            int harga = 0;
            if (rsBarang.next()) harga = rsBarang.getInt("harga_jual");

            int subtotal = harga * jumlah;

            // 🔥 INSERT DETAIL
            PreparedStatement psDetail = conn.prepareStatement(
                    "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, subtotal) VALUES (?, ?, ?, ?)");
            psDetail.setInt(1, idTransaksi);
            psDetail.setInt(2, idBarang);
            psDetail.setInt(3, jumlah);
            psDetail.setInt(4, subtotal);
            psDetail.executeUpdate();

            // 🔥 UPDATE TOTAL
            PreparedStatement psUpdate = conn.prepareStatement(
                    "UPDATE transaksi SET total_harga=? WHERE id_transaksi=?");
            psUpdate.setInt(1, subtotal);
            psUpdate.setInt(2, idTransaksi);
            psUpdate.executeUpdate();

            JOptionPane.showMessageDialog(null, "Transaksi berhasil!");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}
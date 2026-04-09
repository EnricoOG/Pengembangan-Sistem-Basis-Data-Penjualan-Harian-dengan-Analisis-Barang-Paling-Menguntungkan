import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class AnalisisFrame extends JFrame {

    JTable table;
    DefaultTableModel model;

    public AnalisisFrame() {
        setTitle("Analisis Keuntungan");
        setSize(500, 320);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("Analisis Keuntungan per Barang");
        lbl.setBounds(130, 10, 300, 25);
        add(lbl);

        model = new DefaultTableModel();
        model.addColumn("Nama Barang");
        model.addColumn("Total Terjual");
        model.addColumn("Total Profit");

        table = new JTable(model);
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 50, 450, 180);
        add(sp);

        // 🔥 KEMBALI
        JButton btnKembali = new JButton("Kembali");
        btnKembali.setBounds(180, 240, 120, 30);
        add(btnKembali);

        btnKembali.addActionListener(e -> {
            new MenuFrame().setVisible(true);
            dispose();
        });

        tampilAnalisis();

        setVisible(true);
    }

    private void tampilAnalisis() {
        try {
            Connection conn = Koneksi.getKoneksi();

            String sql = "SELECT b.nama_barang, " +
                         "SUM(d.jumlah) AS total_terjual, " +
                         "SUM((b.harga_jual - b.harga_beli) * d.jumlah) AS total_profit " +
                         "FROM detail_transaksi d " +
                         "JOIN barang b ON d.id_barang = b.id_barang " +
                         "GROUP BY b.nama_barang " +
                         "ORDER BY total_profit DESC";

            ResultSet rs = conn.createStatement().executeQuery(sql);

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("nama_barang"),
                    rs.getInt("total_terjual"),
                    rs.getInt("total_profit")
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }
}
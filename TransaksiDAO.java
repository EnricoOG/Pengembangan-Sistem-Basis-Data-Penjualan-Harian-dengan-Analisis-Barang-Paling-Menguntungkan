import java.sql.*;
import java.util.Scanner;

public class TransaksiDAO {

    static Connection conn = Koneksi.getKoneksi();
    static Scanner input = new Scanner(System.in);

    // 🔥 METHOD TRANSAKSI
    public static void tambahTransaksi() {
        try {
            System.out.print("Masukkan ID User: ");
            int idUser = input.nextInt();
            input.nextLine();

            String sqlTransaksi = "INSERT INTO transaksi (id_user, tanggal, total_harga) VALUES (?, NOW(), 0)";
            PreparedStatement ps = conn.prepareStatement(sqlTransaksi, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, idUser);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int idTransaksi = 0;
            if (rs.next()) {
                idTransaksi = rs.getInt(1);
            }

            int lagi;
            do {
                System.out.print("ID Barang: ");
                int idBarang = input.nextInt();

                System.out.print("Jumlah: ");
                int jumlah = input.nextInt();

                String sqlBarang = "SELECT harga_jual FROM barang WHERE id_barang=?";
                PreparedStatement psBarang = conn.prepareStatement(sqlBarang);
                psBarang.setInt(1, idBarang);
                ResultSet rsBarang = psBarang.executeQuery();

                int harga = 0;
                if (rsBarang.next()) {
                    harga = rsBarang.getInt("harga_jual");
                }

                int subtotal = harga * jumlah;

                String sqlDetail = "INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, subtotal) VALUES (?, ?, ?, ?)";
                PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                psDetail.setInt(1, idTransaksi);
                psDetail.setInt(2, idBarang);
                psDetail.setInt(3, jumlah);
                psDetail.setInt(4, subtotal);
                psDetail.executeUpdate();

                System.out.print("Tambah barang lagi? (1=ya / 0=tidak): ");
                lagi = input.nextInt();

            } while (lagi == 1);

            String updateTotal = "UPDATE transaksi SET total_harga = (SELECT SUM(subtotal) FROM detail_transaksi WHERE id_transaksi=?) WHERE id_transaksi=?";
            PreparedStatement psUpdate = conn.prepareStatement(updateTotal);
            psUpdate.setInt(1, idTransaksi);
            psUpdate.setInt(2, idTransaksi);
            psUpdate.executeUpdate();

            System.out.println("Transaksi berhasil!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 🔥 METHOD ANALISIS
    public static void analisisKeuntungan() {
        try {
            String sql = "SELECT b.nama_barang, SUM((b.harga_jual - b.harga_beli) * d.jumlah) AS total_profit " +
                         "FROM detail_transaksi d " +
                         "JOIN barang b ON d.id_barang = b.id_barang " +
                         "GROUP BY b.nama_barang " +
                         "ORDER BY total_profit DESC";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n=== ANALISIS KEUNTUNGAN ===");
            while (rs.next()) {
                System.out.println(
                    rs.getString("nama_barang") + " | Profit: " + rs.getInt("total_profit")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

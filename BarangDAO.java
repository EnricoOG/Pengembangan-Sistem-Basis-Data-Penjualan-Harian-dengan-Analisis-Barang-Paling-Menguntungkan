import java.sql.*;
import java.util.Scanner;

public class BarangDAO implements Operasi {

    static Connection conn = Koneksi.getKoneksi();
    static Scanner input = new Scanner(System.in);

    // 🔥 TAMBAH BARANG
    public static void tambahBarang() {
        try {
            System.out.print("Nama Barang: ");
            input.nextLine(); // 🔥 biar aman dari bug scanner
            String nama = input.nextLine();

            System.out.print("Harga Beli: ");
            int beli = input.nextInt();

            System.out.print("Harga Jual: ");
            int jual = input.nextInt();

            System.out.print("Stok: ");
            int stok = input.nextInt();

            String sql = "INSERT INTO barang (nama_barang, harga_beli, harga_jual, stok) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, nama);
            ps.setInt(2, beli);
            ps.setInt(3, jual);
            ps.setInt(4, stok);

            ps.executeUpdate();

            System.out.println("Barang berhasil ditambahkan!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 🔥 TAMPILKAN BARANG
    public static void tampilBarang() {
        try {
            String sql = "SELECT * FROM barang";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n=== DATA BARANG ===");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_barang") + " | " +
                    rs.getString("nama_barang") + " | " +
                    rs.getInt("harga_jual") + " | " +
                    rs.getInt("stok")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // 🔥 IMPLEMENTASI INTERFACE
    @Override
    public void tambah() {
        BarangDAO.tambahBarang(); // 🔥 FIX penting
    }

    @Override
    public void tampil() {
        BarangDAO.tampilBarang(); // 🔥 FIX penting
    }
}
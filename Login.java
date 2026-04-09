import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== LOGIN SYSTEM ===");
        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();

        try {
            Connection conn = Koneksi.getKoneksi();

            String sql = "SELECT * FROM user WHERE username=? AND password=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
    System.out.println("Login Berhasil!");
    
    // ? TAMBAHKAN INI
    MenuUtama.tampilMenu();

} else {
    System.out.println("Login Gagal!");
}
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MenuFrame extends JFrame {

    public MenuFrame() {
        setTitle("Aplikasi Kasir");
        setSize(350, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        getContentPane().setBackground(new Color(240, 248, 255));

        JLabel title = new JLabel("MENU UTAMA");
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBounds(100, 20, 200, 30);
        add(title);

        JButton btnBarang = new JButton("Data Barang");
        JButton btnTransaksi = new JButton("Transaksi");
        JButton btnAnalisis = new JButton("Analisis");
        JButton btnLogout = new JButton("Logout");

        JButton[] buttons = {btnBarang, btnTransaksi, btnAnalisis, btnLogout};

        int y = 70;
        for (JButton btn : buttons) {
            btn.setBounds(90, y, 160, 35);
            btn.setBackground(new Color(0, 123, 255));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
            add(btn);
            y += 45;
        }

        btnBarang.addActionListener(e -> {
            new BarangFrame();
            dispose();
        });

        btnTransaksi.addActionListener(e -> {
            new TransaksiFrame();
            dispose();
        });

        btnAnalisis.addActionListener(e -> {
            new AnalisisFrame();
            dispose();
        });

        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        setVisible(true);
    }
}
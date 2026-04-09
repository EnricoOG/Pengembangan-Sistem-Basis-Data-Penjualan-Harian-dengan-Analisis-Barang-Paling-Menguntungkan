import java.util.Scanner;

public class MenuUtama {
    public static void tampilMenu() {
        Scanner input = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n=== MENU UTAMA ===");
            System.out.println("1. Data Barang");
            System.out.println("2. Transaksi");
            System.out.println("3. Analisis");
            System.out.println("0. Logout");
            System.out.print("Pilih menu: ");
            pilihan = input.nextInt();

            switch (pilihan) {
                case 1:
    int pilihBarang;
    do {
        System.out.println("\n=== MENU BARANG ===");
        System.out.println("1. Tambah Barang");
        System.out.println("2. Lihat Barang");
        System.out.println("0. Kembali");
        System.out.print("Pilih: ");
        pilihBarang = input.nextInt();
        input.nextLine(); // biar gak bug

        switch (pilihBarang) {
            case 1:
                BarangDAO.tambahBarang();
                break;
            case 2:
                BarangDAO.tampilBarang();
                break;
        }

    } while (pilihBarang != 0);
    break;
                case 2:
                    TransaksiDAO.tambahTransaksi();
                    break;
                case 3:
                    TransaksiDAO.analisisKeuntungan();
                    break;
                case 0:
                    System.out.println("Logout...");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }

        } while (pilihan != 0);
    }
}
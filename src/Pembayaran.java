
import java.util.ArrayList;
import java.util.Scanner;

public class Pembayaran {

    public static boolean prosesPembayaran(
            Scanner input,
            Transaksi transaksi,
            ArrayList<Produk> daftarProduk,
            ArrayList<Transaksi> riwayatTransaksi) {

        if (transaksi == null || transaksi.getDaftarItem().isEmpty()) {
            System.out.println("Tidak ada transaksi yang akan dibayar!");
            return false;
        }

        if (transaksi.isStatusBerhasil()) {
            System.out.println("Transaksi ini sudah berhasil dibayar!");
            return false;
        }

        double totalBayar = transaksi.getTotalHarga();
        double jumlahBayar = 0;
        double kembalian = 0;
        String metodePembayaran = "";

        System.out.println("\n================================");
        System.out.println("       MENU PEMBAYARAN");
        System.out.println("================================");
        System.out.printf("Total yang harus dibayar: Rp %.0f\n", totalBayar);
        System.out.println("1. Tunai");
        System.out.println("2. Transfer");
        System.out.print("Pilih metode pembayaran: ");

        int pilihan = input.nextInt();

        if (pilihan == 1) {
            metodePembayaran = "Tunai";

            System.out.print("Masukkan jumlah uang: Rp ");
            jumlahBayar = input.nextDouble();

            if (jumlahBayar < totalBayar) {
                System.out.println("Pembayaran gagal! Uang yang diberikan kurang.");
                return false;
            }

            kembalian = jumlahBayar - totalBayar;

        } else if (pilihan == 2) {
            metodePembayaran = "Transfer";

            System.out.println("\nSilakan lakukan transfer sebesar:");
            System.out.printf("Rp %.0f\n", totalBayar);

            System.out.print("Apakah transfer sudah berhasil? (1: Ya, 0: Tidak): ");
            int konfirmasi = input.nextInt();

            if (konfirmasi != 1) {
                System.out.println("Pembayaran transfer belum dikonfirmasi.");
                return false;
            }

            jumlahBayar = totalBayar;
            kembalian = 0;

        } else {
            System.out.println("Metode pembayaran tidak valid!");
            return false;
        }

        // Memastikan stok masih mencukupi sebelum pembayaran diselesaikan
        for (DetailTransaksi item : transaksi.getDaftarItem()) {
            if (item.getProduk().stokProduk < item.getJumlah()) {
                System.out.println("Pembayaran gagal! Stok produk "
                        + item.getProduk().namaProduk + " tidak mencukupi.");
                return false;
            }
        }

        // Mengurangi stok setelah pembayaran berhasil
        for (DetailTransaksi item : transaksi.getDaftarItem()) {
            item.getProduk().stokProduk -= item.getJumlah();
        }

        // Menyimpan perubahan stok melalui modul ManajemenProduk
        ManajemenProduk.simpanProduk(daftarProduk);

        // Menyimpan transaksi ke riwayat transaksi
        Transaksi.simpanTransaksiBerhasil(transaksi, riwayatTransaksi);

        System.out.println("\nPembayaran berhasil!");

        // Mencetak struk transaksi
        Struk.cetakStruk(
                transaksi,
                metodePembayaran,
                jumlahBayar,
                kembalian
        );

        return true;
    }
}

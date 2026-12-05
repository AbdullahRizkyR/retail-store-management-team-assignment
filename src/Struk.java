
import java.text.NumberFormat;
import java.util.Locale;

public class Struk {

    public static void cetakStruk(
            Transaksi transaksi,
            String metodePembayaran,
            double jumlahBayar,
            double kembalian) {

        NumberFormat rupiah = NumberFormat.getCurrencyInstance(
                new Locale("id", "ID")
        );

        rupiah.setMaximumFractionDigits(0);

        System.out.println("\n========================================");
        System.out.println("             TOKO RETAIL");
        System.out.println("          STRUK PEMBELIAN");
        System.out.println("========================================");

        System.out.println("ID Transaksi : " + transaksi.getIdTransaksi());
        System.out.println("Tanggal      : " + transaksi.getTanggalTransaksi());

        System.out.println("----------------------------------------");
        System.out.println("Daftar Barang:");

        for (DetailTransaksi item : transaksi.getDaftarItem()) {
            System.out.println("\n" + item.getProduk().namaProduk);
            System.out.println(
                    item.getJumlah() + " x "
                    + rupiah.format(item.getProduk().hargaProduk)
            );

            System.out.println(
                    "Subtotal: " + rupiah.format(item.getSubtotal())
            );
        }

        System.out.println("----------------------------------------");
        System.out.println("Subtotal       : "
                + rupiah.format(transaksi.getSubtotalTransaksi()));

        System.out.println("Diskon         : "
                + rupiah.format(transaksi.getDiskon()));

        System.out.println("Total Belanja  : "
                + rupiah.format(transaksi.getTotalHarga()));

        System.out.println("----------------------------------------");
        System.out.println("Metode Pembayaran : " + metodePembayaran);

        System.out.println("Jumlah Dibayar    : "
                + rupiah.format(jumlahBayar));

        System.out.println("Kembalian         : "
                + rupiah.format(kembalian));

        System.out.println("----------------------------------------");
        System.out.println("Status Pembayaran : BERHASIL");
        System.out.println("========================================");
        System.out.println("       Terima kasih telah berbelanja!");
        System.out.println("========================================");
    }
}

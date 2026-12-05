import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Analitik {

    // Menyimpan ringkasan penjualan satu produk
    public static class ProdukTerjual {
        private final String id;
        private final String nama;
        private int unitTerjual;

        public ProdukTerjual(String id, String nama) {
            this.id = id;
            this.nama = nama;
            this.unitTerjual = 0;
        }

        public String getId() {
            return id;
        }

        public String getNama() {
            return nama;
        }

        public int getUnitTerjual() {
            return unitTerjual;
        }

        private void tambahUnit(int jumlah) {
            this.unitTerjual += jumlah;
        }
    }

    // Menghitung jumlah unit terjual per produk dari seluruh transaksi berhasil
    public static ArrayList<ProdukTerjual> hitungUnitTerjual(ArrayList<Transaksi> riwayatTransaksi) {
        Map<String, ProdukTerjual> peta = new HashMap<>();

        for (Transaksi trx : riwayatTransaksi) {
            if (!trx.isStatusBerhasil()) {
                continue;
            }
            for (DetailTransaksi item : trx.getDaftarItem()) {
                String id = item.getProduk().id.toUpperCase();
                ProdukTerjual pt = peta.get(id);
                if (pt == null) {
                    pt = new ProdukTerjual(item.getProduk().id, item.getProduk().namaProduk);
                    peta.put(id, pt);
                }
                pt.tambahUnit(item.getJumlah());
            }
        }

        return new ArrayList<>(peta.values());
    }

    // Menghitung total seluruh unit yang terjual (semua produk)
    public static int hitungTotalUnitTerjual(ArrayList<Transaksi> riwayatTransaksi) {
        int total = 0;
        for (ProdukTerjual pt : hitungUnitTerjual(riwayatTransaksi)) {
            total += pt.getUnitTerjual();
        }
        return total;
    }

    // Mengurutkan produk dari yang paling laris (unit terjual terbanyak)
    public static void urutkanProdukTerlaris(List<ProdukTerjual> daftar) {
        daftar.sort(
                Comparator.comparingInt(ProdukTerjual::getUnitTerjual).reversed()
                        .thenComparing(ProdukTerjual::getNama, String.CASE_INSENSITIVE_ORDER)
        );
    }

    // Mengambil N produk terlaris
    public static ArrayList<ProdukTerjual> ambilTerlaris(ArrayList<Transaksi> riwayatTransaksi, int n) {
        ArrayList<ProdukTerjual> daftar = hitungUnitTerjual(riwayatTransaksi);
        urutkanProdukTerlaris(daftar);

        int batas = Math.min(n, daftar.size());
        return new ArrayList<>(daftar.subList(0, batas));
    }

    // Menampilkan seluruh produk terjual, diurutkan dari yang terlaris
    public static void tampilkanUrutanTerlaris(ArrayList<Transaksi> riwayatTransaksi) {
        ArrayList<ProdukTerjual> daftar = hitungUnitTerjual(riwayatTransaksi);

        System.out.println("\n================================");
        System.out.println("     PRODUK TERLARIS (SEMUA)");
        System.out.println("================================");

        if (daftar.isEmpty()) {
            System.out.println("Belum ada produk yang terjual.");
            return;
        }

        urutkanProdukTerlaris(daftar);

        int nomor = 1;
        for (ProdukTerjual pt : daftar) {
            System.out.printf("%d. [%s] %s - %d unit\n",
                    nomor++, pt.getId(), pt.getNama(), pt.getUnitTerjual());
        }
        System.out.println("--------------------------------");
        System.out.println("Total unit terjual: " + hitungTotalUnitTerjual(riwayatTransaksi));
    }

    // Menampilkan 3 produk terlaris
    public static void tampilkanTop3(ArrayList<Transaksi> riwayatTransaksi) {
        ArrayList<ProdukTerjual> top = ambilTerlaris(riwayatTransaksi, 3);

        System.out.println("\n================================");
        System.out.println("      3 PRODUK TERLARIS");
        System.out.println("================================");

        if (top.isEmpty()) {
            System.out.println("Belum ada produk yang terjual.");
            return;
        }

        int nomor = 1;
        for (ProdukTerjual pt : top) {
            System.out.printf("%d. [%s] %s - %d unit\n",
                    nomor++, pt.getId(), pt.getNama(), pt.getUnitTerjual());
        }
    }
}
import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class ManajemenProduk {

    public static void simpanProduk(ArrayList<Produk> daftarProduk) {
        try {
            FileWriter writer = new FileWriter("produk.csv");

            for (Produk p : daftarProduk) {
                writer.write(p.id + "," + p.namaProduk + "," +
                        p.kategoriProduk + "," + p.hargaProduk + "," +
                        p.stokProduk + "\n");
            }

            writer.close();
            System.out.println("Data produk berhasil disimpan!");

        } catch (IOException e) {
            System.out.println("Gagal menyimpan data produk!");
        }
    }

    public static void muatProduk(ArrayList<Produk> daftarProduk) {
        File file = new File("produk.csv");

        if (!file.exists()) {
            return;
        }

        try {
            Scanner pembaca = new Scanner(file);

            while (pembaca.hasNextLine()) {
                String baris = pembaca.nextLine();
                String[] data = baris.split(",");

                Produk produk = new Produk(
                        data[0],
                        data[1],
                        data[2],
                        Double.parseDouble(data[3]),
                        Integer.parseInt(data[4]));

                daftarProduk.add(produk);
            }

            pembaca.close();

        } catch (IOException e) {
            System.out.println("Gagal memuat data produk!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Produk> daftarProduk = new ArrayList<>();
        muatProduk(daftarProduk);
        int nomorProduk = daftarProduk.size() + 1;

        int menu = -1;

        while (menu != 0) {
            System.out.println("================================");
            System.out.println("    RETAIL STORE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Semua Produk");
            System.out.println("3. Cari Produk dan Edit Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            menu = input.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("Menu Tambah Produk");
                    System.out.println("1. Makanan");
                    System.out.println("2. Minuman");
                    System.out.println("3. Alat Kebersihan");
                    System.out.println("4. Barang Elektronik");

                    System.out.print("Masukkan angka kategori yang diinginkan");
                    int pilihan = input.nextInt();
                    input.nextLine();

                    String kategori;

                    while (pilihan < 1 || pilihan > 4) {
                        System.out.println("Pilihan tidak valid!");
                        System.out.println("Masukkan pilihan 1-4:");
                        pilihan = input.nextInt();
                    }

                    switch (pilihan) {
                        case 1:
                            kategori = "Makanan";
                            break;
                        case 2:
                            kategori = "Minuman";
                            break;
                        case 3:
                            kategori = "Alat Kebersihan";
                            break;
                        case 4:
                            kategori = "Barang Elektronik";
                            break;
                        default:
                            kategori = "Tidak valid";
                            break;
                    }
                    System.out.println("Kategori dipilih:" + kategori);

                    System.out.println("Masukkan nama produk:");
                    String namaProduk = input.nextLine();

                    System.out.println("Masukkan harga:");
                    Double hargaProduk = input.nextDouble();

                    while (hargaProduk < 0) {
                        System.out.println("Harga tidak valid, silakan input angka di atas 0");
                        System.out.print("Masukkan harga:");
                        hargaProduk = input.nextDouble();
                    }

                    System.out.println("Masukkan stok produk:");
                    int stokProduk = input.nextInt();

                    String idProduk = String.format("P%02d", nomorProduk);

                    Produk produkBaru = new Produk(idProduk, namaProduk, kategori, hargaProduk, stokProduk);
                    daftarProduk.add(produkBaru);
                    simpanProduk(daftarProduk);
                    nomorProduk++;
                    break;
                case 2:
                    if (daftarProduk.isEmpty()) {
                        System.out.println("Belum ada data produk!");
                    } else {
                        for (Produk p : daftarProduk) {
                            System.out.println("Data Produk Tersedia");
                            System.out.println("=========================");
                            System.out.println("ID Produk:" + p.id);
                            System.out.println("Nama Produk:" + p.namaProduk);
                            System.out.println("Kategori:" + p.kategoriProduk);
                            System.out.println("harga produk:" + p.hargaProduk);
                            System.out.println("Stok Produk:" + p.stokProduk);
                        }
                    }
                    break;
                case 3:
                    System.out.println("Menu Cari, Edit, dan Hapus Produk");
                    System.out.println("=========================");

                    if (daftarProduk.isEmpty()) {
                        System.out.println("Belum ada data produk!");
                        break;
                    }

                    input.nextLine();
                    System.out.print("Masukkan nama produk yang dicari: ");
                    String kataKunci = input.nextLine();

                    boolean ditemukan = false;

                    for (int i = 0; i < daftarProduk.size(); i++) {
                        Produk k = daftarProduk.get(i);

                        if (k.namaProduk.toLowerCase().contains(kataKunci.toLowerCase())) {
                            ditemukan = true;

                            System.out.println("\nID Produk: " + k.id);
                            System.out.println("Nama Produk: " + k.namaProduk);
                            System.out.println("Kategori: " + k.kategoriProduk);
                            System.out.println("Harga Produk: " + k.hargaProduk);
                            System.out.println("Stok Produk: " + k.stokProduk);

                            System.out.println("\nPilih tindakan:");
                            System.out.println("1. Edit Stok");
                            System.out.println("2. Hapus Produk");
                            System.out.println("0. Lewati");

                            int tindakan = input.nextInt();

                            if (tindakan == 1) {
                                System.out.print("Masukkan stok baru: ");
                                int stokBaru = input.nextInt();

                                while (stokBaru < 0) {
                                    System.out.println("Stok tidak valid!");
                                    System.out.print("Masukkan stok baru: ");
                                    stokBaru = input.nextInt();
                                }

                                k.stokProduk = stokBaru;
                                simpanProduk(daftarProduk);
                                System.out.println("Stok berhasil diperbarui!");

                            } else if (tindakan == 2) {
                                System.out.print("Yakin ingin menghapus? (1: Ya, 0: Tidak): ");
                                int konfirmasi = input.nextInt();

                                if (konfirmasi == 1) {
                                    daftarProduk.remove(i);
                                    simpanProduk(daftarProduk);
                                    i--;
                                    System.out.println("Produk berhasil dihapus!");
                                }

                            } else if (tindakan == 0) {
                                System.out.println("Produk dilewati.");
                            }
                        }
                    }

                    if (!ditemukan) {
                        System.out.println("Produk tidak ditemukan!");
                    }

                    break;
                case 0:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }

    }
}

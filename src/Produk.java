public class Produk {
    String kategoriProduk;
    String id;
    String namaProduk;
    Double hargaProduk;
    int stokProduk;

    public Produk(String id, String namaProduk, String kategoriProduk, double hargaProduk, int stokProduk) {
        this.id = id;
        this.namaProduk = namaProduk;
        this.kategoriProduk = kategoriProduk;
        this.hargaProduk = hargaProduk;
        this.stokProduk = stokProduk;
    }
}

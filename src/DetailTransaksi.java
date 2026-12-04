public class DetailTransaksi {
    private Produk produk;
    private int jumlah;
    private double subtotal;

    public DetailTransaksi(Produk produk, int jumlah) {
        this.produk = produk;
        this.jumlah = jumlah;
        this.subtotal = hitungSubtotal();
    }

    public double hitungSubtotal() {
        return this.produk.hargaProduk * this.jumlah;
    }

    public Produk getProduk() {
        return produk;
    }

    public int getJumlah() {
        return jumlah;
    }

    public double getSubtotal() {
        return subtotal;
    }
}
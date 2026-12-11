package P07.Quiz;

public class Jualan {
    public Jualan {

    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;
    }
    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
    this.kodeBarang = kodeBarang;
    this.namaBarang = namaBarang;
    this.harga = harga;
    this.stok = stok;
    }

    public String getKodeBarang() {
    return kodeBarang;
    }

    public String getNamaBarang() {
    return namaBarang;
    }

    public double getHarga() {
    return harga;
    }

    public int getStok() {
    return stok;
    }

}

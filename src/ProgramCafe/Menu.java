package ProgramCafe;

// =======================================================================
// [1] CLASS & OBJECT  -> Menu adalah superclass (blueprint objek menu)
// [7] INHERITANCE     -> Menu akan diturunkan ke Makanan & Minuman
// =======================================================================
public abstract class Menu {

    // [2] ATRIBUT + [6] ENCAPSULATION (semua private, tidak bisa diakses langsung dari luar)
    private int nomor;
    private String nama;
    private double harga;
    private String kategori;

    // contructor
    public Menu(int nomor, String nama, double harga, String kategori) {
        this.nomor = nomor;
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }

    // accessor (getter)
    public int getNomor() { return nomor; }
    public String getNama() { return nama; }
    public double getHarga() { return harga; }
    public String getKategori() { return kategori; }

    // mutator (setter)
    public void setNama(String nama) { this.nama = nama; }
    public void setHarga(double harga) { this.harga = harga; }
    public void setKategori(String kategori) { this.kategori = kategori; }

    // polhymorphism -> method abstrak, wajib di-override berbeda oleh setiap subclass
    public abstract void tampilkanDetail();
}
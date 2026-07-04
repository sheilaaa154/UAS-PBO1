package ProgramCafe;

// =======================================================================
// [7] INHERITANCE -> subclass dari Menu, mewarisi atribut & method Menu
// =======================================================================
public class Minuman extends Menu {

    // atribut tambahan khusus Minuman (encapsulation)
    private String jenisMinuman; // "Kopi" atau "Non-Kopi"

    // [3] CONSTRUCTOR -> memanfaatkan constructor superclass lewat super()
    public Minuman(int nomor, String nama, double harga, String jenisMinuman) {
        super(nomor, nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    // [5] ACCESSOR (GETTER)
    public String getJenisMinuman() { return jenisMinuman; }

    // [4] MUTATOR (SETTER)
    public void setJenisMinuman(String jenisMinuman) { this.jenisMinuman = jenisMinuman; }

    // [8] POLYMORPHISM -> overriding tampilkanDetail() versi Minuman (beda dari Makanan)
    @Override
    public void tampilkanDetail() {
        System.out.printf(" %2d. [%-13s] %-32s Rp %,.0f%n",
                getNomor(), jenisMinuman, getNama(), getHarga());
    }
}
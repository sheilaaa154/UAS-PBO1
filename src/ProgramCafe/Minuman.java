package ProgramCafe;

//inhertance
public class Minuman extends Menu {

    // atribut tambahan khusus Minuman (encapsulation)
    private String jenisMinuman; // "Kopi" atau "Non-Kopi"

    // contructor =memanfaatkan constructor superclass lewat super()
    public Minuman(int nomor, String nama, double harga, String jenisMinuman) {
        super(nomor, nama, harga, "Minuman");
        this.jenisMinuman = jenisMinuman;
    }

    // accesessor (getter)
    public String getJenisMinuman() { return jenisMinuman; }

    // mutator (setter)
    public void setJenisMinuman(String jenisMinuman) { this.jenisMinuman = jenisMinuman; }

    // polymorphism = overriding tampilkanDetail() versi Minuman (beda dari Makanan)
    @Override
    public void tampilkanDetail() {
        System.out.printf(" %2d. [%-13s] %-32s Rp %,.0f%n",
                getNomor(), jenisMinuman, getNama(), getHarga());
    }
}
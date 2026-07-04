package ProgramCafe;

// inhertance = subclass dari Menu, mewarisi atribut & method Menu
public class Makanan extends Menu {

    // atribut tambahan khusus Makanan (encapsulation)
    private String jenisMakanan; // "Makanan Berat" atau "Snack"

    // constructor = memanfaatkan constructor superclass lewat super()
    public Makanan(int nomor, String nama, double harga, String jenisMakanan) {
        super(nomor, nama, harga, "Makanan");
        this.jenisMakanan = jenisMakanan;
    }

    // accsessor (getter)
    public String getJenisMakanan() { return jenisMakanan; }

    // mutator (setter)
    public void setJenisMakanan(String jenisMakanan) { this.jenisMakanan = jenisMakanan; }

    // polymorphism = overriding tampilkanDetail() versi Makanan
    @Override
    public void tampilkanDetail() {
        System.out.printf(" %2d. [%-13s] %-32s Rp %,.0f%n",
                getNomor(), jenisMakanan, getNama(), getHarga());
    }
}
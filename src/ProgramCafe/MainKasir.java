package ProgramCafe;

//method main
public class MainKasir {

    public static void main(String[] args) {
        Kasir kasir = new Kasir(); // Object dari class Kasir

        kasir.inisialisasiMenu();
        kasir.tampilkanMenu();
        kasir.prosesPesanan();
        kasir.cetakStruk();
        kasir.tutupScanner();
    }
}
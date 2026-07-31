package ProgramCafe;


public class ItemPesanan {

    //atribut + encapsulation
    private Menu menu;
    private int jumlah;

    // constructor
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    // acesessor(getter)
    public Menu getMenu() { return menu; }
    public int getJumlah() { return jumlah; }

    // mutator (setter)
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    // method tambahan =menghitung subtotal per item
    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }
}
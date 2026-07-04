package ProgramCafe;


public class ItemPesanan {

    //atribut + [6] encapsulation
    private Menu menu;
    private int jumlah;

    // [3] constructor
    public ItemPesanan(Menu menu, int jumlah) {
        this.menu = menu;
        this.jumlah = jumlah;
    }

    // [5] acesessor(getter)
    public Menu getMenu() { return menu; }
    public int getJumlah() { return jumlah; }

    // [4] mutator (setter)
    public void setJumlah(int jumlah) { this.jumlah = jumlah; }

    // method tambahan -> menghitung subtotal per item
    public double getSubtotal() {
        return menu.getHarga() * jumlah;
    }
}
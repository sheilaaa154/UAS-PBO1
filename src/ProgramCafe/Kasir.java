package ProgramCafe;

import java.util.ArrayList;
import java.util.Scanner;

// =======================================================================
// [1] CLASS & OBJECT -> class utama logika kasir (tidak berisi method main,
// method main ada di class terpisah MainKasir.java)
// =======================================================================
public class Kasir {

    // [12] ARRAY / ARRAYLIST
    private ArrayList<Menu> daftarMenu = new ArrayList<>();
    private ArrayList<ItemPesanan> keranjang = new ArrayList<>();

    // [11] IO SEDERHANA -> Scanner untuk input dari kasir
    private Scanner scanner = new Scanner(System.in);

    // -------------------------------------------------------------------
    // Mengisi 45 menu bawaan ke dalam ArrayList daftarMenu
    // [9] SELEKSI (if-else if) dipakai untuk menentukan kategori otomatis
    // berdasarkan rentang nomor menu, lalu membuat object subclass yang sesuai
    // -------------------------------------------------------------------
    private void tambahMenu(int nomor, String nama, double harga) {
        if (nomor >= 1 && nomor <= 10) {
            daftarMenu.add(new Makanan(nomor, nama, harga, "Makanan Berat"));
        } else if (nomor >= 11 && nomor <= 20) {
            daftarMenu.add(new Makanan(nomor, nama, harga, "Snack"));
        } else if (nomor >= 21 && nomor <= 35) {
            daftarMenu.add(new Minuman(nomor, nama, harga, "Non-Kopi"));
        } else if (nomor >= 36 && nomor <= 45) {
            daftarMenu.add(new Minuman(nomor, nama, harga, "Kopi"));
        }
    }

    // [1] method public -> dipanggil dari MainKasir.java
    public void inisialisasiMenu() {
        // Makanan Berat (1-10)
        tambahMenu(1, "Nasi Goreng Spesial", 28000);
        tambahMenu(2, "Mie Goreng Premium", 25000);
        tambahMenu(3, "Ayam Geprek Nasi", 23000);
        tambahMenu(4, "Rice Bowl Chicken Teriyaki", 30000);
        tambahMenu(5, "Kwetiau Goreng Sapi", 32000);
        tambahMenu(6, "Nasi Gila", 26000);
        tambahMenu(7, "Spaghetti Bolognese", 29000);
        tambahMenu(8, "Fettuccine Carbonara", 33000);
        tambahMenu(9, "Nasi Ayam Bakar", 27000);
        tambahMenu(10, "Steak Ayam Crispy", 35000);

        // Snack / Makanan Ringan (11-20)
        tambahMenu(11, "Kentang Goreng (French Fries)", 15000);
        tambahMenu(12, "Cireng Crispy", 12000);
        tambahMenu(13, "Roti Bakar Cokelat Keju", 18000);
        tambahMenu(14, "Pisang Goreng Madu", 16000);
        tambahMenu(15, "Platters (Sosis, Nugget, Kentang)", 25000);
        tambahMenu(16, "Nachos Cheese", 20000);
        tambahMenu(17, "Singkong Goreng Keju", 14000);
        tambahMenu(18, "Garlic Bread", 17000);
        tambahMenu(19, "Dimsum Ayam (4 pcs)", 18000);
        tambahMenu(20, "Onion Rings", 15000);

        // Minuman Non-Kopi (21-35)
        tambahMenu(21, "Es Teh Manis", 7000);
        tambahMenu(22, "Matcha Latte", 22000);
        tambahMenu(23, "Jus Alpukat", 18000);
        tambahMenu(24, "Jus Mangga", 18000);
        tambahMenu(25, "Es Campur", 20000);
        tambahMenu(26, "Es Buah", 20000);
        tambahMenu(27, "Choco Hazelnut", 22000);
        tambahMenu(28, "Taro Latte", 21000);
        tambahMenu(29, "Red Velvet", 21000);
        tambahMenu(30, "Lemon Tea", 12000);
        tambahMenu(31, "Lychee Tea", 15000);
        tambahMenu(32, "Thai Tea", 14000);
        tambahMenu(33, "Green Tea", 14000);
        tambahMenu(34, "Milkshake Vanilla", 19000);
        tambahMenu(35, "Virgin Mojito", 18000);

        // Minuman Kopi (36-45)
        tambahMenu(36, "Espresso", 12000);
        tambahMenu(37, "Americano", 15000);
        tambahMenu(38, "Caffe Latte", 20000);
        tambahMenu(39, "Cappuccino", 20000);
        tambahMenu(40, "Es Kopi Susu Gula Aren", 18000);
        tambahMenu(41, "Caramel Macchiato", 24000);
        tambahMenu(42, "Mochaccino", 22000);
        tambahMenu(43, "Affogato", 18000);
        tambahMenu(44, "Hazelnut Latte", 22000);
        tambahMenu(45, "Cold Brew Coffee", 19000);
    }

    // -------------------------------------------------------------------
    // Menampilkan seluruh daftar menu (1-45) dengan rapi per kategori
    // [10] PERULANGAN (for) dipakai untuk menelusuri ArrayList daftarMenu
    // [8] POLYMORPHISM -> memanggil tampilkanDetail() yang perilakunya
    //     berbeda tergantung objeknya Makanan atau Minuman
    // -------------------------------------------------------------------
    public void tampilkanMenu() {
        System.out.println("=================================================================");
        System.out.println("                     DAFTAR MENU KAFE (1 - 45)                  ");
        System.out.println("=================================================================");

        for (int i = 0; i < daftarMenu.size(); i++) {
            // [9] SELEKSI (if) -> menampilkan judul kategori saat kelompok berganti
            if (i == 0) {
                System.out.println("--- MAKANAN BERAT ---");
            } else if (i == 10) {
                System.out.println("--- SNACK / MAKANAN RINGAN ---");
            } else if (i == 20) {
                System.out.println("--- MINUMAN NON-KOPI ---");
            } else if (i == 35) {
                System.out.println("--- MINUMAN KOPI ---");
            }
            daftarMenu.get(i).tampilkanDetail(); // polymorphism di sini
        }
        System.out.println("=================================================================");
    }

    // -------------------------------------------------------------------
    // Mencari objek Menu berdasarkan nomor (linear search)
    // [10] PERULANGAN (for-each)
    // -------------------------------------------------------------------
    private Menu cariMenuByNomor(int nomor) {
        for (Menu m : daftarMenu) {
            if (m.getNomor() == nomor) {
                return m;
            }
        }
        return null;
    }

    // -------------------------------------------------------------------
    // Proses input pesanan oleh kasir, input berulang sampai ketik 0
    // [10] PERULANGAN (while) + [11] IO SEDERHANA + [13] ERROR HANDLING
    // -------------------------------------------------------------------
    public void prosesPesanan() {
        System.out.println("\nSilakan masukkan pesanan pelanggan.");
        System.out.println("Ketik NOMOR MENU (1-45), atau ketik 0 jika selesai.\n");

        while (true) { // perulangan input sampai kasir mengetik 0
            System.out.print("Nomor menu : ");
            String inputNomor = scanner.nextLine().trim();

            try {
                int nomor = Integer.parseInt(inputNomor);

                // [9] SELEKSI -> proses berhenti jika input 0
                if (nomor == 0) {
                    System.out.println("Input pesanan selesai.\n");
                    break;
                }

                // [9] SELEKSI -> validasi rentang nomor menu
                if (nomor < 1 || nomor > 45) {
                    System.out.println("!! Nomor menu tidak valid. Gunakan nomor 1-45.\n");
                    continue;
                }

                Menu menuDipilih = cariMenuByNomor(nomor);

                System.out.print("Jumlah beli untuk \"" + menuDipilih.getNama() + "\" : ");
                String inputJumlah = scanner.nextLine().trim();
                int jumlah = Integer.parseInt(inputJumlah);

                if (jumlah <= 0) {
                    System.out.println("!! Jumlah harus lebih dari 0.\n");
                    continue;
                }

                keranjang.add(new ItemPesanan(menuDipilih, jumlah));
                System.out.printf(">> Ditambahkan: %s x%d (Rp %,.0f)%n%n",
                        menuDipilih.getNama(), jumlah, menuDipilih.getHarga() * jumlah);

            } catch (NumberFormatException e) {
                // [13] ERROR HANDLING -> menangkap input yang bukan angka
                System.out.println("!! Input harus berupa angka, silakan coba lagi.\n");
            }
        }
    }

    // -------------------------------------------------------------------
    // Menghitung total, meminta uang bayar, lalu mencetak struk akhir
    // [10] PERULANGAN + [11] IO SEDERHANA + [13] ERROR HANDLING
    // -------------------------------------------------------------------
    public void cetakStruk() {
        if (keranjang.isEmpty()) {
            System.out.println("Tidak ada pesanan yang dibuat. Program selesai.");
            return;
        }

        // [10] PERULANGAN -> menjumlah subtotal seluruh item di keranjang
        double subtotal = 0;
        for (ItemPesanan item : keranjang) {
            subtotal += item.getSubtotal();
        }

        double pajak = subtotal * 0.11; // PPN 11%
        double total = subtotal + pajak;

        // Input uang bayar dengan error handling, mengulang sampai valid & cukup
        double uangBayar = 0;
        boolean valid = false;
        while (!valid) {
            System.out.printf("Total yang harus dibayar: Rp %,.0f%n", total);
            System.out.print("Masukkan uang bayar      : ");
            String inputUang = scanner.nextLine().trim();

            try {
                uangBayar = Double.parseDouble(inputUang);

                // [9] SELEKSI -> cek kecukupan uang bayar
                if (uangBayar < total) {
                    System.out.println("!! Uang tidak cukup, silakan masukkan nominal lain.\n");
                } else {
                    valid = true;
                }
            } catch (NumberFormatException e) {
                // [13] ERROR HANDLING -> menangkap input uang yang bukan angka
                System.out.println("!! Input uang tidak valid, harap masukkan angka.\n");
            }
        }

        double kembalian = uangBayar - total;

        // Cetak struk belanja
        System.out.println("\n=================================================================");
        System.out.println("                         STRUK BELANJA KAFE                     ");
        System.out.println("=================================================================");
        for (ItemPesanan item : keranjang) { // [10] PERULANGAN
            System.out.printf("%-30s %2dx  Rp %,10.0f%n",
                    item.getMenu().getNama(), item.getJumlah(), item.getSubtotal());
        }
        System.out.println("-----------------------------------------------------------------");
        System.out.printf("%-30s      Rp %,10.0f%n", "Subtotal", subtotal);
        System.out.printf("%-30s      Rp %,10.0f%n", "PPN 11%", pajak);
        System.out.printf("%-30s      Rp %,10.0f%n", "TOTAL BAYAR", total);
        System.out.printf("%-30s      Rp %,10.0f%n", "Uang Diterima", uangBayar);
        System.out.printf("%-30s      Rp %,10.0f%n", "Kembalian", kembalian);
        System.out.println("=================================================================");
        System.out.println("           Terima kasih sudah berkunjung ke cafe Janji Juang!          ");
        System.out.println("=================================================================");
    }

    // [11] IO SEDERHANA -> tutup Scanner, dipanggil dari MainKasir setelah selesai
    public void tutupScanner() {
        scanner.close();
    }
}
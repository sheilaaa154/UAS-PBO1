# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah aplikasi sistem kasir kafe berbasis console menggunakan Java sebagai tugas akhir dari mata kuliah Pemrograman Berbasis Objek 1.

## Deskripsi

Aplikasi ini mensimulasikan sistem kasir di **Cafe Janji Juang**. Kasir dapat melihat daftar menu (45 item dalam 4 kategori), memasukkan pesanan pelanggan, dan mencetak struk belanja lengkap dengan perhitungan subtotal, PPN 11%, total bayar, dan kembalian.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Constructor, Mutator, Accessor, Encapsulation, Inheritance, Polymorphism, Seleksi, Perulangan, IO Sederhana, Array/ArrayList, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Menu`, `Makanan`, `Minuman`, `ItemPesanan`, `Kasir`, dan `MainKasir` adalah contoh dari class.

```bash
public abstract class Menu {
    ...
}

public class Makanan extends Menu {
    ...
}

public class Minuman extends Menu {
    ...
}

public class ItemPesanan {
    ...
}

public class Kasir {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `new Makanan(...)`, `new Minuman(...)`, dan `new ItemPesanan(...)` adalah contoh pembuatan object.

```bash
daftarMenu.add(new Makanan(nomor, nama, harga, "Makanan Berat"));
daftarMenu.add(new Minuman(nomor, nama, harga, "Kopi"));
keranjang.add(new ItemPesanan(menuDipilih, jumlah));
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nomor`, `nama`, `harga`, dan `kategori` adalah contoh atribut di class `Menu`.

```bash
private int nomor;
private String nama;
private double harga;
private String kategori;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Menu`, `Makanan`, `Minuman`, dan `ItemPesanan`.

```bash
public Menu(int nomor, String nama, double harga, String kategori) {
    this.nomor = nomor;
    this.nama = nama;
    this.harga = harga;
    this.kategori = kategori;
}

public Makanan(int nomor, String nama, double harga, String jenisMakanan) {
    super(nomor, nama, harga, "Makanan");
    this.jenisMakanan = jenisMakanan;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNama`, `setHarga`, `setJenisMakanan`, dan `setJumlah` adalah contoh method mutator.

```bash
public void setNama(String nama) {
    this.nama = nama;
}

public void setHarga(double harga) {
    this.harga = harga;
}

public void setJenisMakanan(String jenisMakanan) {
    this.jenisMakanan = jenisMakanan;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNomor`, `getNama`, `getHarga`, `getKategori`, `getJumlah`, dan `getSubtotal` adalah contoh method accessor.

```bash
public int getNomor() { return nomor; }
public String getNama() { return nama; }
public double getHarga() { return harga; }

public double getSubtotal() {
    return menu.getHarga() * jumlah;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, semua atribut di class `Menu` dan `ItemPesanan` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private int nomor;
private String nama;
private double harga;
private String kategori;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `Makanan` dan `Minuman` mewarisi `Menu` dengan sintaks `extends`.

```bash
public class Makanan extends Menu {
    ...
}

public class Minuman extends Menu {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `tampilkanDetail()` di `Makanan` dan `Minuman` merupakan override dari method abstrak `tampilkanDetail()` di class `Menu`, sehingga perilakunya berbeda tergantung objeknya.

```bash
// Di class Makanan (Override)
@Override
public void tampilkanDetail() {
    System.out.printf(" %2d. [%-13s] %-32s Rp %,.0f%n",
            getNomor(), jenisMakanan, getNama(), getHarga());
}

// Di class Minuman (Override)
@Override
public void tampilkanDetail() {
    System.out.printf(" %2d. [%-13s] %-32s Rp %,.0f%n",
            getNomor(), jenisMinuman, getNama(), getHarga());
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else if` untuk menentukan kategori menu secara otomatis berdasarkan nomor, dan untuk memvalidasi input kasir.

```bash
if (nomor >= 1 && nomor <= 10) {
    daftarMenu.add(new Makanan(nomor, nama, harga, "Makanan Berat"));
} else if (nomor >= 11 && nomor <= 20) {
    daftarMenu.add(new Makanan(nomor, nama, harga, "Snack"));
} else if (nomor >= 21 && nomor <= 35) {
    daftarMenu.add(new Minuman(nomor, nama, harga, "Non-Kopi"));
} else if (nomor >= 36 && nomor <= 45) {
    daftarMenu.add(new Minuman(nomor, nama, harga, "Kopi"));
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk menampilkan menu, loop `for-each` untuk menghitung total, dan loop `while` untuk menerima input pesanan.

```bash
for (int i = 0; i < daftarMenu.size(); i++) {
    daftarMenu.get(i).tampilkanDetail();
}

while (true) {
    System.out.print("Nomor menu : ");
    String inputNomor = scanner.nextLine().trim();
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input kasir dan method `System.out.printf` untuk menampilkan menu serta struk belanja.

```bash
Scanner scanner = new Scanner(System.in);
System.out.print("Nomor menu : ");
String inputNomor = scanner.nextLine().trim();

System.out.printf("%-30s %2dx  Rp %,10.0f%n",
        item.getMenu().getNama(), item.getJumlah(), item.getSubtotal());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, digunakan `ArrayList<Menu>` untuk menyimpan daftar menu dan `ArrayList<ItemPesanan>` untuk menyimpan keranjang pesanan.

```bash
private ArrayList<Menu> daftarMenu = new ArrayList<>();
private ArrayList<ItemPesanan> keranjang = new ArrayList<>();
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangkap `NumberFormatException` saat kasir memasukkan input yang bukan angka pada nomor menu maupun uang bayar.

```bash
try {
    int nomor = Integer.parseInt(inputNomor);
    ...
} catch (NumberFormatException e) {
    System.out.println("!! Input harus berupa angka, silakan coba lagi.");
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat

Nama: Meisheila Leluni Kuswoyo
NPM: 2410010276

# ☕ Coffee Order Refactored

## 📌 Deskripsi
Program ini merupakan aplikasi **pemesanan kopi sederhana** menggunakan bahasa **Java**.  
Aplikasi ini dibuat untuk memenuhi **Tugas 3** yang mengharuskan implementasi **JavaDoc** dan beberapa teknik **refactoring** seperti Extract Class, Extract Method, Replace Magic Number, Rename Variable, dan Simplify Conditional.

---

## ⚙️ Fitur Utama
- Menampilkan menu kopi beserta harga.
- Input jumlah pesanan dan pembayaran.
- Menghitung total harga dan menampilkan struk.
- Validasi pembayaran (menolak jika uang kurang).
- Menggunakan **OOP (Object-Oriented Programming)** dan refactoring modern.

---

## 🧩 Struktur Kelas
### 1️⃣ `Coffee`
Merepresentasikan data menu kopi.  
**Atribut:**
- `name` → Nama kopi
- `price` → Harga kopi

**Method:**
- `getName()`
- `getPrice()`

---

### 2️⃣ `Order`
Merepresentasikan transaksi pesanan pelanggan.  
**Atribut:**
- `coffee` → Objek kopi yang dipilih
- `quantity` → Jumlah pesanan

**Method:**
- `calculateTotal()` → Menghitung total harga
- `printReceipt(int payment)` → Menampilkan struk dan menghitung kembalian

---

### 3️⃣ `CoffeeOrderRefactored`
Kelas utama untuk menjalankan aplikasi.

---

## 🧠 Teknik Refactoring yang Diterapkan
| No | Jenis Refactoring | Keterangan |
|----|--------------------|------------|
| 1 | **Extract Class** | Pisahkan logika `Coffee` dan `Order` ke kelas terpisah |
| 2 | **Extract Method** | Pisahkan perhitungan total ke `calculateTotal()` |
| 3 | **Replace Magic Number** | Ganti angka langsung dengan konstanta atau array menu |
| 4 | **Rename Variable** | Gunakan nama variabel lebih deskriptif (`menuChoice`, `quantity`) |
| 5 | **Inline Temp Variable** | Panggil method langsung tanpa variabel sementara |
| 6 | **Simplify Conditional** | Logika pembayaran dipindah ke `printReceipt()` |

---

## 🧪 Cara Menjalankan
1. Simpan semua file di folder `tugas3/`
2. Buka terminal dan jalankan:
   ```bash
   javac CoffeeOrderRefactored.java
   java tugas3.CoffeeOrderRefactored

package tugas3;

import java.util.Scanner;

/**
 * Program CoffeeOrderRefactored
 * <p>
 * Aplikasi sederhana untuk melakukan pemesanan kopi di kafe.
 * Menggunakan prinsip Object-Oriented Programming dan beberapa teknik refactoring:
 * Extract Class, Extract Method, Replace Magic Number, Rename Variable,
 * Inline Temp Variable, dan Simplify Conditional.
 *
 * @author Rendi
 * @version 1.0
 * @since 2025-10-27
 */

// 1️⃣ Extract Class - Pisahkan logika menu dan pesanan ke kelas terpisah
/**
 * Class Coffee merepresentasikan data dari menu kopi.
 */
class Coffee {
    /** Nama kopi */
    private String name;

    /** Harga kopi */
    private int price;

    /**
     * Constructor Coffee
     *
     * @param name  nama kopi
     * @param price harga kopi
     */
    public Coffee(String name, int price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Mengambil nama kopi.
     *
     * @return nama kopi
     */
    public String getName() {
        return name;
    }

    /**
     * Mengambil harga kopi.
     *
     * @return harga kopi
     */
    public int getPrice() {
        return price;
    }
}

/**
 * Class Order merepresentasikan transaksi pemesanan kopi.
 */
class Order {
    /** Objek kopi yang dipesan */
    private Coffee coffee;

    /** Jumlah pesanan kopi */
    private int quantity;

    /**
     * Constructor Order
     *
     * @param coffee   objek kopi yang dipesan
     * @param quantity jumlah pesanan
     */
    public Order(Coffee coffee, int quantity) {
        this.coffee = coffee;
        this.quantity = quantity;
    }

    // 2️⃣ Extract Method - Pisahkan perhitungan total ke method sendiri
    /**
     * Menghitung total harga pesanan kopi.
     *
     * @return total harga (price * quantity)
     */
    public int calculateTotal() {
        int total = coffee.getPrice() * quantity;

        // 🆕 FITUR TAMBAHAN: Diskon 10% untuk pembelian di atas Rp50.000
        if (total > 50000) {
            int discount = (int) (total * 0.1);
            total -= discount;
            System.out.println("Diskon 10% diterapkan! Anda hemat Rp" + discount);
            System.out.println("ren");
        }

        return total;
    }

    /**
     * Menampilkan struk pemesanan kopi dan menghitung kembalian.
     *
     * @param payment jumlah uang yang dibayarkan oleh pelanggan
     */
    public void printReceipt(int payment) {
        int total = calculateTotal();
        if (payment < total) {
            System.out.println("Uang tidak cukup!");
        } else {
            System.out.println("=== Struk Pemesanan ===");
            System.out.println("Menu  : " + coffee.getName());
            System.out.println("Jumlah: " + quantity);
            System.out.println("Total : Rp" + total);
            System.out.println("Bayar : Rp" + payment);
            System.out.println("Kembali: Rp" + (payment - total));
            System.out.println("Terima kasih sudah memesan!");
        }
    }
}

/**
 * Kelas utama CoffeeOrderRefactored berfungsi sebagai titik masuk program.
 */
public class CoffeeOrderRefactored {

    /**
     * Method utama untuk menjalankan aplikasi pemesanan kopi.
     *
     * @param args argumen baris perintah (tidak digunakan)
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 3️⃣ Replace Magic Number → Ganti angka dengan konstanta (array menu)
        final Coffee[] MENU = {
                new Coffee("Americano", 15000),
                new Coffee("Latte", 20000),
                new Coffee("Cappuccino", 22000)
        };

        System.out.println("=== Menu Coffee ===");
        for (int i = 0; i < MENU.length; i++) {
            System.out.println((i + 1) + ". " + MENU[i].getName() + " - Rp" + MENU[i].getPrice());
        }

        // 4️⃣ Rename Variable - Gunakan nama variabel lebih deskriptif
        System.out.print("Pilih menu (1-" + MENU.length + "): ");
        int menuChoice = sc.nextInt();

        System.out.print("Jumlah pesanan: ");
        int quantity = sc.nextInt();

        System.out.print("Masukkan uang pembayaran: Rp");
        int payment = sc.nextInt();

        // Membuat objek pesanan berdasarkan pilihan user
        Order order = new Order(MENU[menuChoice - 1], quantity);

        // 5️⃣ Inline Temp Variable - langsung panggil method tanpa variabel sementara
        order.printReceipt(payment);

        // 6️⃣ Simplify Conditional / Extract Logic - logika pembayaran dipindahkan ke method printReceipt()
        sc.close();
    }
}

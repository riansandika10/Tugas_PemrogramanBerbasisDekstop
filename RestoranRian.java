import java.util.Scanner;

class Menu {
    String nama;
    double harga;
    String kategori;

    Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class RestoranRian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Inisialisasi Data Menu (Array)
        Menu[] menu = {
            new Menu("Nasi Padang", 25000, "Makanan"),
            new Menu("Ayam Bakar", 20000, "Makanan"),
            new Menu("Sate Kambing", 35000, "Makanan"),
            new Menu("Mie Goreng", 15000, "Makanan"),
            new Menu("Es Teh Manis", 5000, "Minuman"),
            new Menu("Jus Alpukat", 12000, "Minuman"),
            new Menu("Kopi Susu", 10000, "Minuman"),
            new Menu("Mineral Water", 4000, "Minuman")
        };

        // Menampilkan Menu secara Manual (Tanpa Loop)
        System.out.println("=== MENU MAKANAN ===");
        System.out.println("0. " + menu[0].nama + " (Rp " + menu[0].harga + ")");
        System.out.println("1. " + menu[1].nama + " (Rp " + menu[1].harga + ")");
        System.out.println("2. " + menu[2].nama + " (Rp " + menu[2].harga + ")");
        System.out.println("3. " + menu[3].nama + " (Rp " + menu[3].harga + ")");
        System.out.println("\n=== MENU MINUMAN ===");
        System.out.println("4. " + menu[4].nama + " (Rp " + menu[4].harga + ")");
        System.out.println("5. " + menu[5].nama + " (Rp " + menu[5].harga + ")");
        System.out.println("6. " + menu[6].nama + " (Rp " + menu[6].harga + ")");
        System.out.println("7. " + menu[7].nama + " (Rp " + menu[7].harga + ")");

        // Pemesanan Maksimal 4 Menu
        System.out.print("\nPesan Menu 1 (Index 0-7): "); int idx1 = input.nextInt();
        System.out.print("Jumlah: "); int jml1 = input.nextInt();
        
        System.out.print("Pesan Menu 2 (Index 0-7): "); int idx2 = input.nextInt();
        System.out.print("Jumlah: "); int jml2 = input.nextInt();

        System.out.print("Pesan Menu 3 (Index 0-7): "); int idx3 = input.nextInt();
        System.out.print("Jumlah: "); int jml3 = input.nextInt();

        System.out.print("Pesan Menu 4 (Index 0-7): "); int idx4 = input.nextInt();
        System.out.print("Jumlah: "); int jml4 = input.nextInt();

        // Hitung Subtotal
        double subtotal = (menu[idx1].harga * jml1) + (menu[idx2].harga * jml2) + 
                          (menu[idx3].harga * jml3) + (menu[idx4].harga * jml4);

        // Struktur Keputusan
        double diskon = 0;
        if (subtotal > 100000) diskon = 0.1 * subtotal;

        String promoMinuman = "Tidak Ada";
        if (subtotal > 50000) promoMinuman = "Aktif (Beli 1 Gratis 1)";

        double pajak = 0.1 * subtotal;
        double pelayanan = 20000;
        double grandTotal = (subtotal - diskon) + pajak + pelayanan;

        // Cetak Struk Terminal
        System.out.println("\n----------- STRUK RESTORAN RIAN -----------");
        System.out.println(menu[idx1].nama + " x " + jml1 + " : Rp " + (menu[idx1].harga * jml1));
        System.out.println(menu[idx2].nama + " x " + jml2 + " : Rp " + (menu[idx2].harga * jml2));
        System.out.println(menu[idx3].nama + " x " + jml3 + " : Rp " + (menu[idx3].harga * jml3));
        System.out.println(menu[idx4].nama + " x " + jml4 + " : Rp " + (menu[idx4].harga * jml4));
        System.out.println("Subtotal        : Rp " + subtotal);
        System.out.println("Diskon (10%)    : -Rp " + diskon);
        System.out.println("Pajak (10%)     : Rp " + pajak);
        System.out.println("Biaya Pelayanan : Rp " + pelayanan);
        System.out.println("Promo Minuman   : " + promoMinuman);
        System.out.println("TOTAL BAYAR     : Rp " + grandTotal);
    }
}
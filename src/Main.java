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

public class Main {
    static Scanner input = new Scanner(System.in);
    static Menu[] menu = {
        new Menu("Nasi Goreng", 25000, "Makanan"),
        new Menu("Mie Ayam", 20000, "Makanan"),
        new Menu("Sate Ayam", 30000, "Makanan"),
        new Menu("Bakso", 20000, "Makanan"),
        new Menu("Es Teh", 5000, "Minuman"),
        new Menu("Jus Jeruk", 8000, "Minuman"),
        new Menu("Air Mineral", 4000, "Minuman"),
        new Menu("Kopi Hitam", 7000, "Minuman")
    };

    static void tampilkanMenu() {
        System.out.println("\n=== DAFTAR MENU RESTORAN ===");
        System.out.println("-- Makanan --");
        for (int i = 0; i < menu.length; i++) {
            if (menu[i] != null && menu[i].kategori.equals("Makanan")) {
                System.out.println((i + 1) + ". " + menu[i].nama + " - Rp" + menu[i].harga);
            }
        }

        System.out.println("-- Minuman --");
        for (int i = 0; i < menu.length; i++) {
            if (menu[i] != null && menu[i].kategori.equals("Minuman")) {
                System.out.println((i + 1) + ". " + menu[i].nama + " - Rp" + menu[i].harga);
            }
        }
    }

    static void pemesanan() {
        tampilkanMenu();
        double total = 0;
        String pesanan = "";
        boolean adaDiskon = false, adaPromo = false;

        while (true) {
            System.out.print("\nMasukkan nomor menu yang ingin dipesan (atau ketik 0 untuk selesai): ");
            int pilih = input.nextInt();
            if (pilih == 0) break;
            if (pilih < 1 || pilih > menu.length || menu[pilih - 1] == null) {
                System.out.println("Menu tidak tersedia! Coba lagi.");
                continue;
            }

            System.out.print("Jumlah: ");
            int jumlah = input.nextInt();

            double subtotal = menu[pilih - 1].harga * jumlah;
            total += subtotal;
            pesanan += "- " + menu[pilih - 1].nama + " x" + jumlah + " = Rp" + subtotal + "\n";
        }

        double pajak = total * 0.1;
        double biayaPelayanan = 20000;
        double diskon = 0;

        if (total > 100000) {
            diskon = total * 0.1;
            adaDiskon = true;
        } else if (total > 50000) {
            adaPromo = true;
        }

        double totalBayar = total + pajak + biayaPelayanan - diskon;

        // Cetak Struk
        System.out.println("\n=== STRUK PEMBAYARAN ===");
        System.out.println(pesanan);
        System.out.println("Subtotal: Rp" + total);
        System.out.println("Pajak (10%): Rp" + pajak);
        System.out.println("Biaya Pelayanan: Rp" + biayaPelayanan);
        if (adaDiskon) System.out.println("Diskon 10%: -Rp" + diskon);
        if (adaPromo) System.out.println("Promo Beli 1 Gratis 1 (Minuman)");
        System.out.println("----------------------------");
        System.out.println("TOTAL BAYAR: Rp" + totalBayar);
        System.out.println("============================\n");
    }

    static void kelolaMenu() {
        while (true) {
            System.out.println("\n=== MENU KELOLA RESTORAN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Ubah Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali");
            System.out.print("Pilih: ");
            int pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    tambahMenu();
                    break;
                case 2:
                    ubahMenu();
                    break;
                case 3:
                    hapusMenu();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    static void tambahMenu() {
        System.out.print("Nama menu baru: ");
        input.nextLine();
        String nama = input.nextLine();
        System.out.print("Harga: ");
        double harga = input.nextDouble();
        input.nextLine();
        System.out.print("Kategori (Makanan/Minuman): ");
        String kategori = input.nextLine();

        Menu[] temp = new Menu[menu.length + 1];
        System.arraycopy(menu, 0, temp, 0, menu.length);
        temp[menu.length] = new Menu(nama, harga, kategori);
        menu = temp;

        System.out.println("Menu berhasil ditambahkan!");
    }

    static void ubahMenu() {
        tampilkanMenu();
        System.out.print("Masukkan nomor menu yang ingin diubah: ");
        int index = input.nextInt() - 1;
        if (index < 0 || index >= menu.length || menu[index] == null) {
            System.out.println("Menu tidak ditemukan!");
            return;
        }

        System.out.println("Ubah harga untuk " + menu[index].nama + " (Harga lama: Rp" + menu[index].harga + ")");
        System.out.print("Harga baru: ");
        double hargaBaru = input.nextDouble();

        System.out.print("Apakah Anda yakin ingin mengubah? (Ya/Tidak): ");
        input.nextLine();
        String konfirmasi = input.nextLine();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            menu[index].harga = hargaBaru;
            System.out.println("Harga berhasil diubah!");
        } else {
            System.out.println("Perubahan dibatalkan.");
        }
    }

    static void hapusMenu() {
        tampilkanMenu();
        System.out.print("Masukkan nomor menu yang ingin dihapus: ");
        int index = input.nextInt() - 1;
        if (index < 0 || index >= menu.length || menu[index] == null) {
            System.out.println("Menu tidak ditemukan!");
            return;
        }

        System.out.print("Apakah Anda yakin ingin menghapus menu ini? (Ya/Tidak): ");
        input.nextLine();
        String konfirmasi = input.nextLine();
        if (konfirmasi.equalsIgnoreCase("Ya")) {
            menu[index] = null;
            System.out.println("Menu berhasil dihapus!");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("=== SISTEM RESTORAN RIZA RESTO ===");
            System.out.println("1. Pemesanan");
            System.out.println("2. Kelola Menu");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = input.nextInt();

            switch (pilih) {
                case 1:
                    pemesanan();
                    break;
                case 2:
                    kelolaMenu();
                    break;
                case 3:
                    System.out.println("Terima kasih telah menggunakan Riza Resto!");
                    return;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }
}

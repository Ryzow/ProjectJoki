import java.util.Arrays;
import java.util.Scanner;

public class RestoranApp {
    static Scanner sc = new Scanner(System.in);

    static String[] makanan = { "Nasi Goreng", "Ayam Geprek", "Mie Ayam" };
    static int[] hargaMakanan = { 20000, 25000, 18000 };

    static String[] minuman = { "Es Teh", "Jus Jeruk", "Air Mineral" };
    static int[] hargaMinuman = { 5000, 10000, 4000 };

    static double pajak = 0.10;

    public static void main(String[] args) {
        boolean jalan = true;
        while (jalan) {
            System.out.println("\n=== RESTORAN LUNATIC ===");
            System.out.println("1. Tampilkan Menu");
            System.out.println("2. Pesan Menu");
            System.out.println("3. Manajemen Menu (Admin)");
            System.out.println("4. Keluar");
            System.out.print("Pilih menu: ");
            int pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    tampilkanMenu();
                    kembaliKeMenuUtama();
                    break;
                case 2:
                    pesanMenu();
                    kembaliKeMenuUtama();
                    break;
                case 3:
                    adminPanel();
                    break;
                case 4:
                    System.out.println("Terima kasih telah berkunjung!");
                    jalan = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
                    kembaliKeMenuUtama();
                    break;
            }
        }
    }

    static void tampilkanMenu() {
        System.out.println("\n--- MENU MAKANAN ---");
        for (int i = 0; i < makanan.length; i++) {
            System.out.println((i + 1) + ". " + makanan[i] + " - Rp" + hargaMakanan[i]);
        }

        System.out.println("\n--- MENU MINUMAN ---");
        for (int i = 0; i < minuman.length; i++) {
            System.out.println((i + 1) + ". " + minuman[i] + " - Rp" + hargaMinuman[i]);
        }
    }

    static void pesanMenu() {
        tampilkanMenu();

        System.out.print("\nMasukkan jumlah jenis menu yang ingin dipesan: ");
        int jumlahJenis = sc.nextInt();
        sc.nextLine();

        String[] pesanan = new String[jumlahJenis];
        int[] jumlah = new int[jumlahJenis];
        int[] harga = new int[jumlahJenis];

        for (int i = 0; i < jumlahJenis; i++) {
            System.out.print("Masukkan nama menu ke-" + (i + 1) + ": ");
            pesanan[i] = sc.nextLine();
            System.out.print("Masukkan jumlah: ");
            jumlah[i] = sc.nextInt();
            sc.nextLine();

            harga[i] = cariHarga(pesanan[i]);
        }

        cetakStruk(pesanan, jumlah, harga);
    }

    static int cariHarga(String namaMenu) {
        for (int i = 0; i < makanan.length; i++) {
            if (makanan[i].equalsIgnoreCase(namaMenu)) {
                return hargaMakanan[i];
            }
        }
        for (int i = 0; i < minuman.length; i++) {
            if (minuman[i].equalsIgnoreCase(namaMenu)) {
                return hargaMinuman[i];
            }
        }
        return 0;
    }

    static void cetakStruk(String[] pesanan, int[] jumlah, int[] harga) {
        System.out.println("\n====== STRUK PEMESANAN ======");
        int subtotal = 0;
        for (int i = 0; i < pesanan.length; i++) {
            int totalItem = harga[i] * jumlah[i];
            subtotal += totalItem;
            System.out.println(pesanan[i] + " x" + jumlah[i] + " = Rp" + totalItem);
        }

        double totalPajak = subtotal * pajak;
        double total = subtotal + totalPajak;

        if (subtotal > 100000) {
            double diskon = subtotal * 0.10;
            total -= diskon;
            System.out.println("Diskon 10%: -Rp" + (int) diskon);
        }

        System.out.println("Pajak (10%): Rp" + (int) totalPajak);
        System.out.println("TOTAL: Rp" + (int) total);
        System.out.println("==============================");
    }

    static void adminPanel() {
        boolean stay = true;
        while (stay) {
            System.out.println("\n=== MODE ADMIN ===");
            System.out.println("1. Tambah Menu");
            System.out.println("2. Edit Harga Menu");
            System.out.println("3. Hapus Menu");
            System.out.println("4. Kembali ke Menu Utama");
            System.out.print("Pilih: ");
            int pilih = sc.nextInt();
            sc.nextLine();

            switch (pilih) {
                case 1:
                    tambahMenu();
                    break;
                case 2:
                    editHarga();
                    break;
                case 3:
                    hapusMenu();
                    break;
                case 4:
                    stay = false;
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        }
    }

    static void tambahMenu() {
        System.out.println("\nPilih kategori menu yang ingin ditambahkan:");
        System.out.println("1. Makanan");
        System.out.println("2. Minuman");
        System.out.print("Pilih kategori: ");
        int kategori = sc.nextInt();
        sc.nextLine();

        System.out.print("Masukkan nama menu baru: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan harga: ");
        int harga = sc.nextInt();
        sc.nextLine();

        if (kategori == 1) {
            makanan = Arrays.copyOf(makanan, makanan.length + 1);
            hargaMakanan = Arrays.copyOf(hargaMakanan, hargaMakanan.length + 1);
            makanan[makanan.length - 1] = nama;
            hargaMakanan[hargaMakanan.length - 1] = harga;
            System.out.println("Menu makanan berhasil ditambahkan!");
        } else if (kategori == 2) {
            minuman = Arrays.copyOf(minuman, minuman.length + 1);
            hargaMinuman = Arrays.copyOf(hargaMinuman, hargaMinuman.length + 1);
            minuman[minuman.length - 1] = nama;
            hargaMinuman[hargaMinuman.length - 1] = harga;
            System.out.println("Menu minuman berhasil ditambahkan!");
        } else {
            System.out.println("Kategori tidak valid!");
        }

        kembaliKeMenuUtama();
    }

    static void editHarga() {
        tampilkanMenu();
        System.out.print("\nMasukkan nama menu yang ingin diubah harganya: ");
        String nama = sc.nextLine();
        System.out.print("Masukkan harga baru: ");
        int hargaBaru = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < makanan.length; i++) {
            if (makanan[i].equalsIgnoreCase(nama)) {
                hargaMakanan[i] = hargaBaru;
                System.out.println("Harga berhasil diperbarui!");
                kembaliKeMenuUtama();
                return;
            }
        }

        for (int i = 0; i < minuman.length; i++) {
            if (minuman[i].equalsIgnoreCase(nama)) {
                hargaMinuman[i] = hargaBaru;
                System.out.println("Harga berhasil diperbarui!");
                kembaliKeMenuUtama();
                return;
            }
        }

        System.out.println("Menu tidak ditemukan!");
        kembaliKeMenuUtama();
    }

    static void hapusMenu() {
        tampilkanMenu();
        System.out.print("\nMasukkan nama menu yang ingin dihapus: ");
        String nama = sc.nextLine();

        for (int i = 0; i < makanan.length; i++) {
            if (makanan[i].equalsIgnoreCase(nama)) {
                makanan = hapusElemen(makanan, i);
                hargaMakanan = hapusElemen(hargaMakanan, i);
                System.out.println("Menu makanan berhasil dihapus!");
                kembaliKeMenuUtama();
                return;
            }
        }

        for (int i = 0; i < minuman.length; i++) {
            if (minuman[i].equalsIgnoreCase(nama)) {
                minuman = hapusElemen(minuman, i);
                hargaMinuman = hapusElemen(hargaMinuman, i);
                System.out.println("Menu minuman berhasil dihapus!");
                kembaliKeMenuUtama();
                return;
            }
        }

        System.out.println("Menu tidak ditemukan!");
        kembaliKeMenuUtama();
    }

    static String[] hapusElemen(String[] arr, int index) {
        String[] baru = new String[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index)
                baru[j++] = arr[i];
        }
        return baru;
    }

    static int[] hapusElemen(int[] arr, int index) {
        int[] baru = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != index)
                baru[j++] = arr[i];
        }
        return baru;
    }

    static void kembaliKeMenuUtama() {
        System.out.print("\nTekan ENTER untuk kembali ke menu utama...");
        sc.nextLine();
    }
}

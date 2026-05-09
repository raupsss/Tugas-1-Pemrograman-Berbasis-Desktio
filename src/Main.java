import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Input Menu Restoran (Menggunakan Array, Minimal 4 Makanan, 4 Minuman)
        Menu[] menuRestoran = new Menu[8];
        menuRestoran[0] = new Menu("Nasi Padang", 30000, "Makanan");
        menuRestoran[1] = new Menu("Nasi Goreng", 25000, "Makanan");
        menuRestoran[2] = new Menu("Sate Ayam", 20000, "Makanan");
        menuRestoran[3] = new Menu("Mie Goreng", 15000, "Makanan");
        menuRestoran[4] = new Menu("Es Teh", 5000, "Minuman");
        menuRestoran[5] = new Menu("Es Jeruk", 8000, "Minuman");
        menuRestoran[6] = new Menu("Kopi Susu", 12000, "Minuman");
        menuRestoran[7] = new Menu("Jus Alpukat", 15000, "Minuman");

        // Menampilkan Menu ke layar (tanpa perulangan)
        System.out.println("=========================================");
        System.out.println("        MENU RESTORAN KITA");
        System.out.println("=========================================");
        System.out.println("--- KATEGORI MAKANAN ---");
        System.out.println("1. " + menuRestoran[0].nama + " \t- Rp " + menuRestoran[0].harga);
        System.out.println("2. " + menuRestoran[1].nama + " \t- Rp " + menuRestoran[1].harga);
        System.out.println("3. " + menuRestoran[2].nama + " \t- Rp " + menuRestoran[2].harga);
        System.out.println("4. " + menuRestoran[3].nama + " \t- Rp " + menuRestoran[3].harga);
        System.out.println("\n--- KATEGORI MINUMAN ---");
        System.out.println("5. " + menuRestoran[4].nama + " \t\t- Rp " + menuRestoran[4].harga);
        System.out.println("6. " + menuRestoran[5].nama + " \t- Rp " + menuRestoran[5].harga);
        System.out.println("7. " + menuRestoran[6].nama + " \t- Rp " + menuRestoran[6].harga);
        System.out.println("8. " + menuRestoran[7].nama + " \t- Rp " + menuRestoran[7].harga);
        System.out.println("=========================================\n");

        // 2. Pemesanan (Maksimal 4 menu, tanpa perulangan)
        System.out.println("Masukkan pesanan Anda (Maksimal 4 item).");
        System.out.println("Format input: Nama Menu = Jumlah (Contoh: Nasi Padang = 2)");
        System.out.println("Jika pesanan kurang dari 4, kosongkan dan tekan Enter pada pesanan berikutnya.\n");

        String pesanan1 = "", pesanan2 = "", pesanan3 = "", pesanan4 = "";
        int qty1 = 0, qty2 = 0, qty3 = 0, qty4 = 0;

        // Pesanan 1
        System.out.print("Pesanan 1: ");
        String input1 = scanner.nextLine();
        if (!input1.isBlank() && input1.contains("=")) {
            String[] parts = input1.split("=");
            pesanan1 = parts[0].trim();
            qty1 = Integer.parseInt(parts[1].trim());
        }

        // Pesanan 2
        System.out.print("Pesanan 2: ");
        String input2 = scanner.nextLine();
        if (!input2.isBlank() && input2.contains("=")) {
            String[] parts = input2.split("=");
            pesanan2 = parts[0].trim();
            qty2 = Integer.parseInt(parts[1].trim());
        }

        // Pesanan 3
        System.out.print("Pesanan 3: ");
        String input3 = scanner.nextLine();
        if (!input3.isBlank() && input3.contains("=")) {
            String[] parts = input3.split("=");
            pesanan3 = parts[0].trim();
            qty3 = Integer.parseInt(parts[1].trim());
        }

        // Pesanan 4
        System.out.print("Pesanan 4: ");
        String input4 = scanner.nextLine();
        if (!input4.isBlank() && input4.contains("=")) {
            String[] parts = input4.split("=");
            pesanan4 = parts[0].trim();
            qty4 = Integer.parseInt(parts[1].trim());
        }

        // 3. Menghitung Total Biaya
        double subtotal = 0;
        double harga1 = 0, harga2 = 0, harga3 = 0, harga4 = 0;
        String kat1 = "", kat2 = "", kat3 = "", kat4 = "";

        // Struktur Keputusan untuk mencari harga dan kategori pesanan 1-4
        if (qty1 > 0) {
            harga1 = cariHarga(pesanan1, menuRestoran);
            kat1 = cariKategori(pesanan1, menuRestoran);
            subtotal += (harga1 * qty1);
        }
        if (qty2 > 0) {
            harga2 = cariHarga(pesanan2, menuRestoran);
            kat2 = cariKategori(pesanan2, menuRestoran);
            subtotal += (harga2 * qty2);
        }
        if (qty3 > 0) {
            harga3 = cariHarga(pesanan3, menuRestoran);
            kat3 = cariKategori(pesanan3, menuRestoran);
            subtotal += (harga3 * qty3);
        }
        if (qty4 > 0) {
            harga4 = cariHarga(pesanan4, menuRestoran);
            kat4 = cariKategori(pesanan4, menuRestoran);
            subtotal += (harga4 * qty4);
        }

        // 3a & 3b. Skenario Keputusan Diskon dan Penawaran
        double diskon10Persen = 0;
        double diskonBOGO = 0;
        String infoBOGO = "";

        // Syarat Beli 1 Gratis 1 Minuman (Jika Subtotal > 50000)
        if (subtotal > 50000) {
            if (kat1.equalsIgnoreCase("Minuman") && qty1 >= 1) {
                if (qty1 >= 2) diskonBOGO = harga1;
                else infoBOGO = "Gratis 1 " + pesanan1;
            } else if (kat2.equalsIgnoreCase("Minuman") && qty2 >= 1) {
                if (qty2 >= 2) diskonBOGO = harga2;
                else infoBOGO = "Gratis 1 " + pesanan2;
            } else if (kat3.equalsIgnoreCase("Minuman") && qty3 >= 1) {
                if (qty3 >= 2) diskonBOGO = harga3;
                else infoBOGO = "Gratis 1 " + pesanan3;
            } else if (kat4.equalsIgnoreCase("Minuman") && qty4 >= 1) {
                if (qty4 >= 2) diskonBOGO = harga4;
                else infoBOGO = "Gratis 1 " + pesanan4;
            }
        }

        // Syarat Diskon 10% (Jika Subtotal > 100000)
        if (subtotal > 100000) {
            diskon10Persen = subtotal * 0.10;
        }

        // Perhitungan Akhir
        double totalSetelahDiskon = subtotal - diskon10Persen - diskonBOGO;
        double biayaPajak = totalSetelahDiskon * 0.10; // Pajak 10%
        double biayaPelayanan = 20000;
        double totalBayarKeseluruhan = totalSetelahDiskon + biayaPajak + biayaPelayanan;


        // 4. Mencetak Struk Pesanan
        System.out.println("\n\n=========================================");
        System.out.println("             STRUK PESANAN");
        System.out.println("=========================================");
        System.out.println("Daftar Pesanan:");
        if (qty1 > 0) System.out.println("- " + pesanan1 + "\t x " + qty1 + "  @Rp" + harga1 + " \t= Rp" + (harga1 * qty1));
        if (qty2 > 0) System.out.println("- " + pesanan2 + "\t x " + qty2 + "  @Rp" + harga2 + " \t= Rp" + (harga2 * qty2));
        if (qty3 > 0) System.out.println("- " + pesanan3 + "\t x " + qty3 + "  @Rp" + harga3 + " \t= Rp" + (harga3 * qty3));
        if (qty4 > 0) System.out.println("- " + pesanan4 + "\t x " + qty4 + "  @Rp" + harga4 + " \t= Rp" + (harga4 * qty4));

        System.out.println("-----------------------------------------");
        System.out.println("Subtotal \t\t: Rp " + subtotal);

        // Menampilkan Info Diskon jika ada
        if (diskon10Persen > 0) {
            System.out.println("Diskon 10% (> Rp100rb)\t: -Rp " + diskon10Persen);
        }
        if (diskonBOGO > 0) {
            System.out.println("Diskon Promo BOGO\t: -Rp " + diskonBOGO);
        }
        if (!infoBOGO.isEmpty()) {
            System.out.println("Promo BOGO Aktif\t: " + infoBOGO);
        }

        System.out.println("-----------------------------------------");
        System.out.println("Harga Setelah Diskon \t: Rp " + totalSetelahDiskon);
        System.out.println("Pajak (10%) \t\t: Rp " + biayaPajak);
        System.out.println("Biaya Pelayanan \t: Rp " + biayaPelayanan);
        System.out.println("=========================================");
        System.out.println("TOTAL BAYAR \t\t: Rp " + totalBayarKeseluruhan);
        System.out.println("=========================================");

        scanner.close();
    }

    // Method untuk Mencari Harga tanpa perulangan (Hanya menggunakan IF-ELSE)
    public static double cariHarga(String namaMenu, Menu[] m) {
        if (namaMenu.equalsIgnoreCase(m[0].nama)) return m[0].harga;
        else if (namaMenu.equalsIgnoreCase(m[1].nama)) return m[1].harga;
        else if (namaMenu.equalsIgnoreCase(m[2].nama)) return m[2].harga;
        else if (namaMenu.equalsIgnoreCase(m[3].nama)) return m[3].harga;
        else if (namaMenu.equalsIgnoreCase(m[4].nama)) return m[4].harga;
        else if (namaMenu.equalsIgnoreCase(m[5].nama)) return m[5].harga;
        else if (namaMenu.equalsIgnoreCase(m[6].nama)) return m[6].harga;
        else if (namaMenu.equalsIgnoreCase(m[7].nama)) return m[7].harga;
        else return 0;
    }

    // Method untuk Mencari Kategori tanpa perulangan (Hanya menggunakan IF-ELSE)
    public static String cariKategori(String namaMenu, Menu[] m) {
        if (namaMenu.equalsIgnoreCase(m[0].nama)) return m[0].kategori;
        else if (namaMenu.equalsIgnoreCase(m[1].nama)) return m[1].kategori;
        else if (namaMenu.equalsIgnoreCase(m[2].nama)) return m[2].kategori;
        else if (namaMenu.equalsIgnoreCase(m[3].nama)) return m[3].kategori;
        else if (namaMenu.equalsIgnoreCase(m[4].nama)) return m[4].kategori;
        else if (namaMenu.equalsIgnoreCase(m[5].nama)) return m[5].kategori;
        else if (namaMenu.equalsIgnoreCase(m[6].nama)) return m[6].kategori;
        else if (namaMenu.equalsIgnoreCase(m[7].nama)) return m[7].kategori;
        else return "Tidak Ditemukan";
    }
}
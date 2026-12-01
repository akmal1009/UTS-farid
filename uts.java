
import java.util.Scanner;

public class uts {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===============================");
        System.out.println("          UISI CINEMA          ");
        System.out.println("===============================");
        String nama;
        System.out.print("Nama Pemesan : ");
        nama = input.nextLine();
        int pilihfilm;
        String film;
        System.out.println("\n===== FILM HARI INI =====");
        System.out.println("1. Laskar Teknologi");
        System.out.println("2. Kode Rahasia");
        System.out.println("3. Jejak Algoritma");
        System.out.println("Pilih Film (1-3): ");
        pilihfilm = input.nextInt();

        switch (pilihfilm) {
            case 1:
                film = "Laskar Teknologi";
                break;
            case 2:
                film = "Kode Rahasia";
                break;
            case 3:
                film = "Jejak Algoritma";
                break;
            default:
                System.out.println("Pilihan film tidak valid!");
                input.close();
                return;
        }

        int pilihhari;
        System.out.println("\n=== PILIH HARI ===");
        System.out.println("1. Senin");
        System.out.println("2. Selasa");
        System.out.println("3. Rabu");
        System.out.println("4. Kamis");
        System.out.println("5. Jumat");
        System.out.println("6. Sabtu");
        System.out.println("7. Minggu");
        System.out.println("Pilih Hari (1-7): ");
        pilihhari = input.nextInt();

        String hari;
        switch (pilihhari) {
            case 1:
                hari = "Senin";
                break;
            case 2:
                hari = "Selasa";
                break;
            case 3:
                hari = "Rabu";
                break;
            case 4:
                hari = "Kamis";
                break;
            case 5:
                hari = "Jumat";
                break;
            case 6:
                hari = "Sabtu";
                break;
            case 7:
                hari = "Minggu";
                break;
            default:
                System.out.println("Pilihan hari tidak valid!");
                input.close();
                return;
        }

        int jumlahtiket;
        System.out.println("\n=== JUMLAH TIKET ===");
        System.out.println("Masukkan jumlah tiket (1-6): ");
        jumlahtiket = input.nextInt();

        while (jumlahtiket < 1 || jumlahtiket > 6) {
            System.out.println("Maksimal 6 tiket per transaksi");
            System.out.print("Masukkan jumlah tiket kembali: ");
            jumlahtiket = input.nextInt();
        }
        System.out.println("Jumlah tiket berhasil dipilih: " + jumlahtiket);
    
        int pilihkursi;
        String kursi;
        System.out.println("\n=== PILIH KURSI ===");
        System.out.println("1. Regular");
        System.out.println("2. VIP");
        System.out.println("Pilih Kursi (1-2): ");
        pilihkursi = input.nextInt();

        int hargatiket;
         if (pilihkursi == 1) {
            kursi = "Regular";
            hargatiket = 50000;
        } else if (pilihkursi == 2) {
            kursi = "VIP";
            hargatiket = 65000;
        } else {
            System.out.println("Pilihan kursi tidak valid!");
            input.close();
            return;
        }

        System.out.println("\n=== TAMBAHAN MAKANAN ===");
        System.out.println("1. Ya");
        System.out.println("2. Tidak");
        System.out.print("Tambah Popcorn (1-2): ");
        int pilihpopcorn = input.nextInt();

        int popcorn = 0;
        if (pilihpopcorn == 1) {
            popcorn = 25000;
        } else if (pilihpopcorn == 2) {
            popcorn = 0;
        } else {
            System.out.println("Pilihan popcorn tidak valid!");
            input.close();
            return;
        }

        System.out.println("\n===== TAMBAHAN MINUMAN =====");
        System.out.println("1. Ya");
        System.out.println("2. Tidak");
        System.out.println("Tambah Minuman (1-2): ");
        int pilihminuman = input.nextInt();

        int minuman = 0;
        if (pilihminuman == 1) {
            minuman = 12000;
        } else if (pilihminuman == 2) {
            minuman = 0;
        } else {
            System.out.println("Pilihan minuman tidak valid!");
            input.close();
            return;
        }

        int subtotal;
        subtotal = jumlahtiket * hargatiket;
        int diskon = 0;
        if (jumlahtiket >= 4) {
            diskon = subtotal * 10 / 100;
        } else {
            diskon = 0;
        }

        int total;
        total = subtotal - diskon + popcorn + minuman;
        int uangbayar;
        System.out.println("\n=== PEMBAYARAN ===");
        System.out.println("Total Pembayaran: Rp" + total);

        System.out.print("Masukkan Uang Pembayaran: Rp");
        uangbayar = input.nextInt();

        while (uangbayar < total) {
            System.out.println("Uang pembayaran tidak cukup!");

            System.out.print("Masukkan uang pembayaran kembali: Rp");
            uangbayar = input.nextInt();
        }

        int kembalian;
        kembalian = uangbayar - total;
        System.out.println("\n=================================");
        System.out.println("          UISI CINEMA            ");
        System.out.println("          TIKET BIOSKOP           ");
        System.out.println("=================================");
        System.out.println("Nama Pemesan : " + nama);
        System.out.println("Film         : " + film);
        System.out.println("Hari         : " + hari);
        System.out.println("Kursi        : " + kursi);
        System.out.println("Jumlah       : " + jumlahtiket + " tiket");
        System.out.println("---------------------------------");
        System.out.println("Harga Tiket  : Rp" + hargatiket);
        System.out.println("Diskon 10%   : Rp" + diskon);
        System.out.println("Popcorn      : Rp" + popcorn);
        System.out.println("Minuman      : Rp" + minuman);
        System.out.println("Subtotal     : Rp" + subtotal);
        System.out.println("---------------------------------");
        System.out.println("Total Bayar  : Rp" + total);
        System.out.println("Uang Bayar   : Rp" + uangbayar);
        System.out.println("Kembalian    : Rp" + kembalian);
        System.out.println("---------------------------------");
        System.out.println("       SELAMAT MENONTON!          ");
        System.out.println("=================================");
        input.close();
    }
}
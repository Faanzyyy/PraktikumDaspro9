package Pertemuan14;
import java.util.Scanner;

public class Kafe09 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman.");
        }
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println(" ===== MENU RESTO KAFE ===== ");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("=========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga09(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int hitungDiskon (int total, String kodePromo, boolean isMember) {
        int persen = 0;
        
        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode Promo Tidak Valid!!");
        }

        if (isMember) {
            persen += 10;
        }
        int nominalDiskon = (int) (total * (persen / 100.0));
        return nominalDiskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama pengguna : ");
        String namaPelanggan = sc.nextLine();
        System.out.print("Apakah member? (true / false) : ");
        boolean isMember = sc.nextBoolean();
        System.out.print("Masukkan jam kunjung : ");
        int jamKunjung = sc.nextInt();

        Menu(namaPelanggan, isMember, jamKunjung);

        String tambah = "";
        int totalKeseluruhan = 0;

        do {
            System.out.print("Masukkan pilihan menu : ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                sc.nextLine();
            } else {
                System.out.print("Masukkan banyak item : ");
                int banyakItem = sc.nextInt();
                sc.nextLine();

                int subtotal = hitungTotalHarga09(pilihanMenu, banyakItem);
                totalKeseluruhan += subtotal;
                System.out.println("Subtotal item ini : Rp. " + subtotal);
            }

            System.out.print("Apakah ingin menambah menu? (y/t): ");
            tambah = sc.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.print("Masukkan kode promo : ");
        String kodePromo = sc.nextLine();

        int nominalDiskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalBayar = totalKeseluruhan - nominalDiskon;

        System.out.println("\n===== REKAP PEMBAYARAN =====");
        System.out.println("Harga Sebelum Diskon : Rp. " + totalKeseluruhan);
        System.out.println("Potongan Diskon      : Rp. " + nominalDiskon);
        System.out.println("Total Harus Dibayar  : Rp. " + totalBayar);
        sc.close();
    }
}
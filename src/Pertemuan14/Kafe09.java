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
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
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

        System.out.print("Masukkan pilihan menu : ");
        int pilihanMenu = sc.nextInt();
        System.out.print("Masukkan banyak item : ");
        int banyakItem = sc.nextInt();

        int totalBayar = hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);
        System.out.println("Total yang harus dibayar adalah : Rp. " +totalBayar);
    }
}

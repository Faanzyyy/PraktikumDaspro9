package Pertemuan14;
import java.util.Scanner;

public class hitungBalok09 {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i = 1; i <= 3; i++) {
            System.out.println("\n=== Balok ke-" + i + " ===");
            System.out.print("Masukkan Panjang: ");
            int p = sc.nextInt();

            System.out.print("Masukkan Lebar: ");
            int l = sc.nextInt();

            System.out.print("Masukkan Tinggi: ");
            int t = sc.nextInt();

            int luasPermukaan = hitungLuasPermukaanBalok(p, l, t);
            int volume = hitungVolume(t, p, l);

            System.out.println("Luas Permukaan Balok ke-" + i + " adalah " + luasPermukaan);
            System.out.println("Volume Balok ke-" + i + " adalah " + volume);
        }
    }
}
package Pertemuan15;

import java.util.Scanner;

public class internet09 {
    static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        int jumlahBerhasil;
        double rata, total = 0;

        jumlahBerhasil = 5 -jumlahGagal;
        if (jumlahBerhasil > 0) {
            for (int i = 0; i < 5; i++) {
                if (hasilUji[i] != 0) {
                    total += hasilUji[i];
                }
            }
            rata = total / jumlahBerhasil;
        } else {
            rata = 0;
        }
        return rata;
    }
    static String tentukanStatus(double rataRata) {
        String status;
        if (rataRata >= 20) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double hasilUji[] = new double[5];
        double rataRata;
        int jumlahGagal = 0;
        String status;

        System.out.println("===== Uji Kecepatan Internet =====");
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        rataRata = hitungRataRata(hasilUji, jumlahGagal);
        status = tentukanStatus(rataRata);

        System.out.println("\n===== Hasil =====");
        System.out.println("Jumlah uji gagal = " + jumlahGagal);
        System.out.printf("Rata Rata         = %.2f Mbps%n", rataRata);
        System.out.println("Status           = " + status);
    }
}

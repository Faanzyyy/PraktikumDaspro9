package Pertemuan15;

import java.util.Scanner;

public class pegawai09 {
    static int cariJamTerbanyak(int[] jamPegawai) {
        int maxJam = jamPegawai[0];
        for (int j = 1; j < 5; j++) {
            if (jamPegawai[j] > maxJam) {
                maxJam = jamPegawai[j];
            }
        }
        return maxJam;
    }
    static String tentukanStatusLembur(int totalJam) {
        String status;
        if (totalJam > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jumlahPegawai, jamTerbanyak;
        String statusLembur;
        int[] totalPerHari = {0, 0, 0, 0, 0};
        int hariTertinggi = 1;
        int maxJamHari = 0;

        System.out.println("========================================");
        System.out.println("        REKAP JAM KERJA PEGAWAI");
        System.out.println("========================================");
        System.out.print("Jumlah pegawai : ");
        jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n----------------------------------------");
            System.out.println("PEGAWAI KE-" + (i + 1));
            System.out.println("----------------------------------------");
            System.out.print("Nama           : ");
            nama[i] = sc.nextLine();

            int totalJamPegawai = 0;

            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam hari ke-" + (j + 1) + "   : ");
                    jamKerja[i][j] = sc.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("  >> Jam tidak valid (0-12), ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);

                totalJamPegawai += jamKerja[i][j];
                totalPerHari[j] += jamKerja[i][j];
            }
            sc.nextLine();

            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            statusLembur = tentukanStatusLembur(totalJamPegawai);

            System.out.println("\n  Hasil " + nama[i]);
            System.out.println("  Total jam     : " + totalJamPegawai + " jam");
            System.out.println("  Jam terbanyak : " + jamTerbanyak + " jam");
            System.out.println("  Status        : " + statusLembur);
        }

        maxJamHari = totalPerHari[0];
        hariTertinggi = 1;

        System.out.println("\n========================================");
        System.out.println("        TOTAL JAM PER HARI");
        System.out.println("========================================");
        System.out.printf("%-10s | %s%n", "Hari", "Total Jam");
        System.out.println("-----------+----------------------------");
        for (int j = 0; j < 5; j++) {
            System.out.printf("Hari ke-%-2d | %d jam%n", (j + 1), totalPerHari[j]);
            if (totalPerHari[j] > maxJamHari) {
                maxJamHari = totalPerHari[j];
                hariTertinggi = j + 1;
            }
        }
        System.out.println("========================================");
        System.out.println("Hari tertinggi : Hari ke-" + hariTertinggi
                + " (" + maxJamHari + " jam)");
        System.out.println("========================================");
    }
}
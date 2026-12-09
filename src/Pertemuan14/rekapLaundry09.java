package Pertemuan14;
import java.util.Scanner;

public class rekapLaundry09 {
    static int lebarKolomNama(String[] layanan) {
        int lebar = "Layanan".length();
        for (String nama : layanan) {
            if (nama.length() > lebar) {
                lebar = nama.length();
            }
        }
        return lebar + 2;
    }
    static int[][] inputData(Scanner sc, String[] layanan, int jumlahHari) {
        int[][] data = new int[layanan.length][jumlahHari];
        System.out.println("\n===== Input Berat Cucian (kg) =====");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println("\n--- " + layanan[i] + " ---");
            for (int j = 0; j < jumlahHari; j++) {
                System.out.print("Hari ke-" + (j + 1) + " : ");
                data[i][j] = sc.nextInt();
            }
        }
        return data;
    }
    static void tampilTabel(int[][] data, String[] layanan, int[] harga) {
        int lebarNama = lebarKolomNama(layanan);
        int jumlahHari = data[0].length;

        System.out.println("\n===== Rekap Berat Cucian (kg) =====");
        System.out.printf("%-" + lebarNama + "s %-12s", "Layanan", "Harga / Kg");
        for (int j = 0; j < jumlahHari; j++) {
            System.out.printf("%11s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        System.out.println("-".repeat(lebarNama + 1 + 12 + 11 * jumlahHari));

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-" + lebarNama + "s Rp%-10d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%11d", data[i][j]);
            }
            System.out.println();
        }
    }
    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int berat : data[idxLayanan]) {
            total += berat;
        }
        return total;
    }
    static void tampilTotalPerLayanan(int[][] data, String[] layanan) {
        int lebarNama = lebarKolomNama(layanan);
        System.out.println("\n===== Total Berat Per Layanan =====");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-" + lebarNama + "s : %d kg%n", layanan[i], totalPerLayanan(data, i));
        }
    }
    static void tampilLayananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }
    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int totalMax = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > totalMax) {
                totalMax = total;
                idxMax = j;
            }
        }
        return idxMax;
    }
    static void tampilPendapatan(int[][] data, String[] layanan, int[] harga) {
        int lebarNama = lebarKolomNama(layanan);
        long totalSemua = 0;

        System.out.println("\n===== Pendapatan =====");
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            System.out.printf("%-" + lebarNama + "s : Rp%,d%n", layanan[i], pendapatan);
            totalSemua += pendapatan;
        }
        System.out.printf("%-" + lebarNama + "s : Rp%,d%n", "Total", totalSemua);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Input Data Laundry =====");
        System.out.print("Jumlah layanan : ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Jumlah hari    : ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.println("\n--- Layanan ke-" + (i + 1) + " ---");
            System.out.print("Nama layanan : ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg : ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        int[][] data = inputData(sc, layanan, jumlahHari);

        tampilTabel(data, layanan, harga);
        tampilTotalPerLayanan(data, layanan);
        tampilLayananTertinggi(data, layanan);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));
        tampilPendapatan(data, layanan, harga);

        sc.close();
    }
}
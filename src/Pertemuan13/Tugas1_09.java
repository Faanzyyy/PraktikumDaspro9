package Pertemuan13;
import java.util.Scanner;

public class Tugas1_09{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int responden = 10, pertanyaan = 6;
        int survei [][] = new int[responden][pertanyaan];
        int total , totalSemua ;

        for (int i = 0; i < responden; i++) {
            System.out.println("Responden " + (i + 1));
            for (int j = 0; j < pertanyaan; j++) {
                do {
                    System.out.print(" Pertanyaan " + (j + 1) + " (1-5): ");
                    survei[i][j] = sc.nextInt();
                    if (survei[i][j] < 1 || survei [i] [j] > 5) {
                        System.out.println("Nilai harus 1-5, input ulang");
                    }
                    
                } while (survei[i][j] < 1 || survei [i] [j] > 5);
            }
        }
        for (int i = 0; i < responden; i++) {
            total = 0;
            for (int j = 0; j < pertanyaan; j++) {
                total += survei [i][j];
            }
            System.out.printf("\nRata-rata Responden %d : %.2f%n", i+1, (double) total / pertanyaan);
        }

        System.out.println("\nRata-rata per pertanyaan:");
        for (int j = 0; j < pertanyaan; j++) {
            total = 0;
            for (int i = 0; i < responden; i++) {
                total += survei[i][j];
            }
            System.out.printf("Rata-rata pertanyaan %d : %.2f%n", j+1, (double) total / responden);
        }
        totalSemua = 0;
        for (int i = 0; i < responden; i++) {
            for (int j = 0; j < pertanyaan; j++) {
                totalSemua += survei[i][j];
            }
        }
        System.out.printf("Rata-rata keseluruhan : %.2f%n", (double) totalSemua / (responden * pertanyaan));
    }
}
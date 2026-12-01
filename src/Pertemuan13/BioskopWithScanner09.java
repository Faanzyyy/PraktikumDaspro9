package Pertemuan13;
import java.util.Scanner;
public class BioskopWithScanner09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int baris, kolom, menu;
        String nama,pilihan;
        String [][] penonton = new String[4][2];

        while (true) {
            System.out.println("=== MENU BIOSKOP ===");
            System.out.println("1. Input data penonton");
            System.out.println("2. Tampilkan Daftar Penonton");
            System.out.println("3. Exit");
            System.out.print("Pilih menu : ");
            menu = sc.nextInt();
            sc.nextLine();
            

            switch (menu) {
                case 1:
                    System.out.print("Masukkan nama: ");
                    nama = sc.nextLine();
                    do {
                    System.out.print("Masukkan baris (1-4): ");
                    baris = sc.nextInt();
                    if (baris < 1 || baris > 4) {
                        System.out.println("Baris " + baris + " tidak tersedia! Pilih baris 1-4.");
                    }
                    } while (baris < 1 || baris > 4);
                    do {
                    System.out.print("Masukkan kolom (1-2): ");
                    kolom = sc.nextInt();
                    if (kolom < 1 || kolom > 4) {
                        System.out.println("Kolom " + kolom + " tidak tersedia! Pilih kolom 1-4.");
                    }
                    } while (kolom < 1 || kolom > 4);
                    sc.nextLine();

                    if (baris < 1 || baris > 4 || kolom < 1 || kolom > 2) {
                        System.out.println("Baris atau kolom tidak valid!");
                    } else if (penonton [baris - 1][kolom - 1 ] != null) {
                        System.out.println("Kursi sudah terisi oleh " + penonton[baris-1][kolom -1]);
                    } else {
                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data penonton berhasil disimpan.");
                    }
                    break;
                case 2:
                    System.out.println("---- DAFTAR PENONTON ----");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] +"\t");
                            }
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Menu tidak tersedia, pilih 1-3.");
                    break;
            }
        }
    }
}

package Pertemuan14;
import java.util.Scanner;

public class hitungBalok09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int p,l,t,L,vol;

        System.out.print("Masukkan Panjang: ");
        p = sc.nextInt();

        System.out.print("Masukkan Luas: ");
        l = sc.nextInt();

        System.out.print("Masukkan tinggi: ");
        t = sc.nextInt();

        L = p * l;
        System.out.println("Luas Persegi Panjang adalah " + L);
        vol = p * l * t;
        System.out.println("Volume Balok adalah " + vol);
        
    }
}

package Pertemuan15;

import java.util.Scanner;

public class nilaiMhs09 {
    static double hitungNA(double kuis, double uts, double uas, double rataTugas) {
        double na;
        na = (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
        return na;
    }
    static String tentukanStatus(double na) {
        String status = "";
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        double kuis,uts,uas;
        double [] tugas = new double[5];
        double totalTugas = 0,rataTugas,na;
        int  i, jumlahMhs, jumlahLulus, jumlahTidakLulus;
        char tambah;
        String nama, status;

        jumlahMhs = 0;
        jumlahLulus = 0;
        jumlahTidakLulus = 0;

        do {        
            totalTugas = 0;
            System.out.print("Masukkan Nama Mahasiswa : ");
            nama = sc.nextLine();
            jumlahMhs++;

            do {
                System.out.print("Masukkan Nilai Kuis : ");
                kuis = sc.nextDouble();
                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai Tidak Valid.");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan Nilai UTS : ");
                uts = sc.nextDouble();
                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai Tidak Valid.");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan Nilai UAS : ");
                uas = sc.nextDouble();
                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai Tidak Valid");
                }
            } while (uas < 0 || uas > 100);

            for (i = 0; i < tugas.length; i++) { 
                do {
                    System.out.print("Masukkan nilai Tugas-" + (i + 1) + " : ");
                    tugas[i] = sc.nextDouble(); 
                    if (tugas[i] < 0 || tugas [i] > 100) {
                        System.out.println("Nilai Tidak Valid.");
                    }
                } while (tugas[i] < 0 || tugas [i] > 100);
                totalTugas += tugas[i];
                }
                rataTugas = totalTugas / tugas.length;
                System.out.println("Rata rata tugas = " + rataTugas);

                na = hitungNA(kuis, uts, uas, rataTugas);
                status = tentukanStatus(na);

                if (status.equals("LULUS")) {
                    jumlahLulus++;
                } else {
                    jumlahTidakLulus++;
                }
            
                System.out.println("Apakah ingin menambah mahasiswa? (y/t): ");
                tambah = sc.next().charAt(0);
                sc.nextLine();
                } while (tambah == 'y' || tambah == 'Y');

                System.out.println("========== REKAP ==========");
                System.out.println("Jumlah Mahasiswa    : " + jumlahMhs);
                System.out.println("Jumlah Lulus        : " + jumlahLulus);
                System.out.println("Jumlah Tidak Lulus  : " + jumlahTidakLulus);
                System.out.println("===========================");
            }   
}

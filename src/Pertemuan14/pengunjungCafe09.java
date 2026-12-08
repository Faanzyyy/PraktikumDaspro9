package Pertemuan14;

public class pengunjungCafe09 {
    static void daftarPengunjung(String... namaPengunjung, int... nomorMeja ) {
        System.out.println("Daftar nama Pengunjung: ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung( );
    }
}
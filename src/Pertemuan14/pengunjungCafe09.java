package Pertemuan14;

public class pengunjungCafe09 {
    static void daftarPengujung (String... namaPengunjung) {
        System.out.println("Daftar nama Pengunjung: ");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }
    
    public static void main(String[] args) {
        daftarPengujung("Ali", "Budi", "Citra");
        daftarPengujung("Doni", "Eti", "Fahmi", "Galih");
    }
}

import java.util.Scanner;

public class Projek {

    // 1. FUNGSI VOID (Menampilkan Header / Menu)
    public static void tampilkanHeader() {
        System.out.println("=========================================");
        System.out.println("   SISTEM BOOKING LAPANGAN FUTSAL        ");
        System.out.println("=========================================");
    }

    // 2. FUNGSI VOID DENGAN PARAMETER (Proses Cetak Struk Booking)
    public static void cetakStruk(String nama, String lapangan, int jam, int totalHarga) {
        System.out.println("\n-----------------------------------------");
        System.out.println("           STRUK BOOKING FUTSAL          ");
        System.out.println("-----------------------------------------");
        System.out.println("Nama Pemesan   : " + nama);
        System.out.println("Tipe Lapangan  : " + lapangan);
        System.out.println("Lama Sewa      : " + jam + " Jam");
        System.out.println("Total Bayar    : Rp " + totalHarga);
        System.out.println("-----------------------------------------");
        System.out.println("  *Terima kasih telah melakukan booking!*");
        System.out.println("-----------------------------------------");
    }

    // 3. FUNGSI WITH RETURN VALUE (Menghitung Total Bayar Sewa)
    public static int hitungTotalHarga(int hargaPerJam, int lamaJam) {
        return hargaPerJam * lamaJam; // Mengembalikan nilai total
    }

    // METHOD MAIN (Program Utama)
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Memanggil fungsi void tanpa parameter
        tampilkanHeader();

        // Input data booking dari user
        System.out.print("Masukkan Nama Pemesan  : ");
        String namaPemesan = input.nextLine();

        System.out.print("Pilih Lapangan (A/B)   : ");
        String jenisLapangan = input.nextLine();

        System.out.print("Lama Sewa (Jam)        : ");
        int lamaSewa = input.nextInt();

        int hargaPerJam = 100000;

        // Memanggil fungsi yang mengembalikan nilai (Return Value)
        int totalBayar = hitungTotalHarga(hargaPerJam, lamaSewa);

        // Memanggil fungsi void dengan parameter untuk cetak hasil
        cetakStruk(namaPemesan, jenisLapangan, lamaSewa, totalBayar);

        input.close();
    }
}
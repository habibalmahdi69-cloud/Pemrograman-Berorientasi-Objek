import java.util.Scanner;

public class Projek {
    static int[] jadwalA = new int[24];
    static int[] jadwalB = new int[24];

    public static void tampilkanHeader() {
        System.out.println("=========================================");
        System.out.println("   SISTEM BOOKING LAPANGAN FUTSAL");
        System.out.println("=========================================");
    }

    public static void cetakStruk(String nama, String lapangan, int jam, int totalHarga) {
        System.out.println("\nNama Pemesan  : " + nama);
        System.out.println("Tipe Lapangan : " + lapangan);
        System.out.println("Jam Booking   : " + jam + ":00");
        System.out.println("Total Bayar   : Rp " + totalHarga);
    }

    public static int hitungTotalHarga(int harga, int jam) {
        return harga * jam;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        tampilkanHeader();

        System.out.print("Nama Pemesan        : ");
        String nama = input.nextLine();
        System.out.print("Pilih Lapangan (A/B): ");
        String lapangan = input.nextLine();
        System.out.print("Jam Mulai (0-23)    : ");
        int jam = input.nextInt();
        System.out.print("Lama Sewa (Jam)     : ");
        int lama = input.nextInt();

        int[] jadwal = jadwalA;
        if (lapangan.equals("B")) jadwal = jadwalB;

        if ((lapangan.equals("A") || lapangan.equals("B")) &&
            jam >= 0 && jam < 24 && lama > 0 && jam + lama <= 24) {
            int tersedia = 1;
            for (int i = jam; i < jam + lama; i++)
                if (jadwal[i] == 1) tersedia = 0;

            if (tersedia == 1) {
                for (int i = jam; i < jam + lama; i++) jadwal[i] = 1;
                cetakStruk(nama, "Lapangan " + lapangan, jam,
                           hitungTotalHarga(100000, lama));
            } else System.out.println("Maaf, lapangan penuh pada jam tersebut.");
        } else System.out.println("Input tidak valid!");

        input.close();
    }
}
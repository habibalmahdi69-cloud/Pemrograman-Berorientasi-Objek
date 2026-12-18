package Pertemuan06.Projek;
import java.util.Scanner;

class Booking {
    private String nama;
    private String lapangan;
    private int jam;
    private int lama;

    // constructor: mengisi semua data saat objek dibuat
    public Booking(String nama, String lapangan, int jam, int lama) {
        this.nama = nama;
        this.lapangan = lapangan;
        this.jam = jam;
        this.lama = lama;
    }

    // getter
    public String getNama() {
        return nama; }
    public String getLapangan() {
        return lapangan; }
    public int getJam() {
        return jam; }
    public int getLama() {
        return lama; }

    // setter (lama harus lebih dari 0)
    public void setNama(String nama) { this.nama = nama; }
    public void setLama(int lama) {
        if (lama > 0) this.lama = lama;
    }

    // harga Rp100.000 per jam
    public int hitungTotal() {
        return lama * 100000;
    }

    public void tampil() {
        System.out.println("Nama Pemesan  : " + nama);
        System.out.println("Lapangan      : " + lapangan);
        System.out.println("Jam           : " + jam + ":00 - " + (jam + lama) + ":00");
        System.out.println("Total Bayar   : Rp " + hitungTotal());
        System.out.println("---------------------------");
    }
}

public class Project {
    static Scanner input = new Scanner(System.in);
    static Booking[] daftar = new Booking[50];   // menyimpan semua booking
    static int jumlah = 0;                       // jumlah booking saat ini
    static int[] jadwalA = new int[24];          // 0 = kosong, 1 = terisi
    static int[] jadwalB = new int[24];

    public static void main(String[] args) {
        int pilih;

        do {
            System.out.println("=== BOOKING LAPANGAN FUTSAL ===");
            System.out.println("1. Booking");
            System.out.println("2. Lihat data booking");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();                    // buang sisa Enter

            switch (pilih) {
                case 1:
                    tambahData();
                    break;
                case 2:
                    lihatData();
                    break;
                case 0:
                    System.out.println("Program selesai.");
                    break;
                default:
                    System.out.println("Menu tidak ada.");
            }
            System.out.println();
        } while (pilih != 0);
    }

    // true jika semua jam yang dipesan masih kosong
    static boolean tersedia(int[] jadwal, int jam, int lama) {
        for (int i = jam; i < jam + lama; i++) {
            if (jadwal[i] == 1) return false;
        }
        return true;
    }

    static void tambahData() {
        if (jumlah == daftar.length) {
            System.out.println("Data sudah penuh.");
            return;
        }

        System.out.print("Nama pemesan        : ");
        String nama = input.nextLine();
        System.out.print("Pilih lapangan (A/B): ");
        String lapangan = input.nextLine().toUpperCase();
        System.out.print("Jam mulai (0-23)    : ");
        int jam = input.nextInt();
        System.out.print("Lama sewa (jam)     : ");
        int lama = input.nextInt();
        input.nextLine();

        // validasi input
        if (!(lapangan.equals("A") || lapangan.equals("B"))
                || jam < 0 || lama <= 0 || jam + lama > 24) {
            System.out.println("Input tidak valid!");
            return;
        }

        // pilih jadwal sesuai lapangan
        int[] jadwal = jadwalA;
        if (lapangan.equals("B")) jadwal = jadwalB;

        // cek bentrok
        if (!tersedia(jadwal, jam, lama)) {
            System.out.println("Maaf, lapangan penuh pada jam tersebut.");
            return;
        }

        // tandai jadwal, simpan booking
        for (int i = jam; i < jam + lama; i++) jadwal[i] = 1;
        daftar[jumlah] = new Booking(nama, lapangan, jam, lama);
        jumlah++;

        System.out.println("\nBooking berhasil!");
        daftar[jumlah - 1].tampil();
    }

    static void lihatData() {
        if (jumlah == 0) {
            System.out.println("Belum ada data.");
            return;
        }
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Booking ke-" + (i + 1));
            daftar[i].tampil();
        }
    }
}
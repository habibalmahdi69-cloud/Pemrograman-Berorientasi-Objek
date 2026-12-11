package Projekan;
import java.util.Scanner;

class Lapangan {
    private String nama;
    private int harga;
    private String lantai;

    public Lapangan(String nama, int harga, String lantai) {
        this.nama = nama;
        this.harga = harga;
        this.lantai = lantai;
    }

    public String getNama() { return nama; }
    public int getHarga() { return harga; }

    public void tampilInfo() {
        System.out.println("Lapangan " + nama + " | " + lantai + " | Rp " + harga + " per jam");
    }
}

class LapanganA extends Lapangan {
    public LapanganA() { super("A", 100000, "Vinyl"); }
}

class LapanganB extends Lapangan {
    public LapanganB() { super("B", 150000, "Rumput Sintetis"); }
}

class Booking {
    private String nama;
    private Lapangan lapangan;
    private int jam;
    private int lama;

    public Booking(String nama, Lapangan lapangan, int jam, int lama) {
        this.nama = nama;
        this.lapangan = lapangan;
        this.jam = jam;
        this.lama = lama;
    }

    public int hitungTotal() { return lama * lapangan.getHarga(); }

    public void tampil() {
        System.out.println("Nama Pemesan : " + nama);
        System.out.println("Lapangan     : " + lapangan.getNama());
        System.out.println("Jam          : " + jam + ":00 - " + (jam + lama) + ":00");
        System.out.println("Total Bayar  : Rp " + hitungTotal());
        System.out.println("---------------------------");
    }
}

public class Projek {
    static Scanner input = new Scanner(System.in);
    static Booking[] daftar = new Booking[50];
    static int jumlah = 0;
    static int[] jadwalA = new int[24];
    static int[] jadwalB = new int[24];
    static LapanganA lapA = new LapanganA();
    static LapanganB lapB = new LapanganB();

    public static void main(String[] args) {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("=== BOOKING LAPANGAN FUTSAL ===");
            System.out.println("1. Booking");
            System.out.println("2. Lihat data booking");
            System.out.println("3. Demo memory management");
            System.out.println("4. Info lapangan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) tambahData();
            else if (pilih == 2) lihatData();
            else if (pilih == 3) demoMemory();
            else if (pilih == 4) { lapA.tampilInfo(); lapB.tampilInfo(); }
            else if (pilih == 0) System.out.println("Program selesai.");
            else System.out.println("Menu tidak ada.");
            System.out.println();
        }
    }

    static int cekJadwal(int[] jadwal, int jam, int lama) {
        for (int i = jam; i < jam + lama; i++) {
            if (jadwal[i] == 1) return 0;
        }
        return 1;
    }

    static void isiJadwal(int[] jadwal, int jam, int lama) {
        for (int i = jam; i < jam + lama; i++) jadwal[i] = 1;
    }

    static void tambahData() {
        System.out.print("Nama pemesan         : ");
        String nama = input.nextLine();
        System.out.print("Pilih lapangan (A/B) : ");
        String pilihan = input.nextLine().toUpperCase();
        System.out.print("Jam mulai (0-23)     : ");
        int jam = input.nextInt();
        System.out.print("Lama sewa (jam)      : ");
        int lama = input.nextInt();
        input.nextLine();

        if (!pilihan.equals("A") && !pilihan.equals("B")) { System.out.println("Lapangan tidak valid!"); return; }
        if (jam < 0 || jam > 23) { System.out.println("Jam mulai tidak valid!"); return; }
        if (lama <= 0 || jam + lama > 24) { System.out.println("Lama sewa tidak valid!"); return; }

        Lapangan lap = lapA;
        int[] jadwal = jadwalA;
        if (pilihan.equals("B")) { lap = lapB; jadwal = jadwalB; }

        if (cekJadwal(jadwal, jam, lama) == 0) { System.out.println("Maaf, lapangan penuh pada jam tersebut."); return; }

        isiJadwal(jadwal, jam, lama);
        daftar[jumlah] = new Booking(nama, lap, jam, lama);
        jumlah++;
        System.out.println("Booking berhasil!");
        daftar[jumlah - 1].tampil();
    }

    static void lihatData() {
        if (jumlah == 0) System.out.println("Belum ada data.");
        for (int i = 0; i < jumlah; i++) {
            System.out.println("Booking ke-" + (i + 1));
            daftar[i].tampil();
        }
    }

    static void demoMemory() {
        System.out.println("Mulai demoMemory()");
        prosesBooking();
        System.out.println("Selesai demoMemory()");

        int jamMulai = 19;
        geserJam(jamMulai);
        System.out.println("Di luar geserJam : jamMulai = " + jamMulai);

        int[] contoh = new int[24];
        System.out.println("Sebelum isiJadwal : contoh[10] = " + contoh[10]);
        isiJadwal(contoh, 10, 2);
        System.out.println("Sesudah isiJadwal : contoh[10] = " + contoh[10]);
    }

    static void prosesBooking() {
        System.out.println("  Mulai prosesBooking()");
        periksaJadwal();
        System.out.println("  Selesai prosesBooking()");
    }

    static void periksaJadwal() {
        System.out.println("    Mulai periksaJadwal()");
        System.out.println("    Selesai periksaJadwal()");
    }

    static void geserJam(int jam) {
        jam = jam + 5;
        System.out.println("Di dalam geserJam : jam = " + jam);
    }
}

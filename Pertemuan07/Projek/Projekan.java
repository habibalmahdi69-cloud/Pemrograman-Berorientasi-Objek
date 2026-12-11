package Projek;
import java.util.Scanner;

class Booking {
    private String nama;
    private String lapangan;
    private int jam;
    private int lama;

    // constructor: mengisi data saat objek dibuat
    public Booking(String nama, String lapangan, int jam, int lama) {
        this.nama = nama;
        this.lapangan = lapangan;
        this.jam = jam;
        this.lama = lama;
    }

    // getter: untuk membaca data
    public String getNama() {
        return nama;
    }

    public String getLapangan() {
        return lapangan;
    }

    public int getJam() {
        return jam;
    }

    public int getLama() {
        return lama;
    }

    // setter: untuk mengubah data (lama harus lebih dari 0)
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLama(int lama) {
        if (lama > 0) {
            this.lama = lama;
        }
    }

    // harga Rp100.000 per jam
    public int hitungTotal() {
        return lama * 100000;
    }

    public void tampil() {
        System.out.println("Nama Pemesan : " + nama);
        System.out.println("Lapangan     : " + lapangan);
        System.out.println("Jam          : " + jam + ":00 - " + (jam + lama) + ":00");
        System.out.println("Total Bayar  : Rp " + hitungTotal());
        System.out.println("---------------------------");
    }
}

public class Projekan {
    static Scanner input = new Scanner(System.in);
    static Booking[] daftar = new Booking[50];   // tempat menyimpan booking
    static int jumlah = 0;                       // jumlah booking saat ini
    static int[] jadwalA = new int[24];          // 0 = kosong, 1 = terisi
    static int[] jadwalB = new int[24];

    public static void main(String[] args) {
        int pilih = -1;

        while (pilih != 0) {
            System.out.println("=== BOOKING LAPANGAN FUTSAL ===");
            System.out.println("1. Booking");
            System.out.println("2. Lihat data booking");
            System.out.println("3. Demo memory management");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                tambahData();
            } else if (pilih == 2) {
                lihatData();
            } else if (pilih == 3) {
                demoMemory();
            } else if (pilih == 0) {
                System.out.println("Program selesai.");
            } else {
                System.out.println("Menu tidak ada.");
            }
            System.out.println();
        }
    }

    // mengecek jadwal: hasil 1 = semua jam kosong, hasil 0 = ada jam yang terisi
    static int cekJadwal(int[] jadwal, int jam, int lama) {
        int hasil = 1;
        for (int i = jam; i < jam + lama; i++) {
            if (jadwal[i] == 1) {
                hasil = 0;
            }
        }
        return hasil;
    }

    // menandai jam menjadi terisi
    static void isiJadwal(int[] jadwal, int jam, int lama) {
        for (int i = jam; i < jam + lama; i++) {
            jadwal[i] = 1;
        }
    }

    static void tambahData() {
        System.out.print("Nama pemesan         : ");
        String nama = input.nextLine();
        System.out.print("Pilih lapangan (A/B) : ");
        String lapangan = input.nextLine();
        lapangan = lapangan.toUpperCase();
        System.out.print("Jam mulai (0-23)     : ");
        int jam = input.nextInt();
        System.out.print("Lama sewa (jam)      : ");
        int lama = input.nextInt();
        input.nextLine();

        // validasi input, satu per satu
        if (!lapangan.equals("A") && !lapangan.equals("B")) {
            System.out.println("Lapangan tidak valid!");
            return;
        }
        if (jam < 0 || jam > 23) {
            System.out.println("Jam mulai tidak valid!");
            return;
        }
        if (lama <= 0 || jam + lama > 24) {
            System.out.println("Lama sewa tidak valid!");
            return;
        }

        // pilih jadwal sesuai lapangan
        int[] jadwal = jadwalA;
        if (lapangan.equals("B")) {
            jadwal = jadwalB;
        }

        // cek bentrok
        if (cekJadwal(jadwal, jam, lama) == 0) {
            System.out.println("Maaf, lapangan penuh pada jam tersebut.");
            return;
        }

        // tandai jadwal dan simpan booking
        isiJadwal(jadwal, jam, lama);
        daftar[jumlah] = new Booking(nama, lapangan, jam, lama);
        jumlah++;

        System.out.println("Booking berhasil!");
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

    // ===== PERTEMUAN 7: MEMORY MANAGEMENT =====

    static void demoMemory() {
        // a. urutan pemanggilan method
        System.out.println("--- a. Calling Sequence ---");
        System.out.println("Mulai demoMemory()");
        prosesBooking();
        System.out.println("Selesai demoMemory()");

        // b. simple variable: nilai disalin
        System.out.println("--- b. Simple Variable ---");
        int jamMulai = 19;
        System.out.println("Sebelum geserJam : jamMulai = " + jamMulai);
        geserJam(jamMulai);
        System.out.println("Sesudah geserJam : jamMulai = " + jamMulai);

        // c. reference variable: alamat dikirim
        System.out.println("--- c. Reference Variable ---");
        int[] jadwalContoh = new int[24];
        System.out.println("Sebelum isiJadwal : jadwalContoh[10] = " + jadwalContoh[10]);
        isiJadwal(jadwalContoh, 10, 2);
        System.out.println("Sesudah isiJadwal : jadwalContoh[10] = " + jadwalContoh[10]);

        Booking contoh = new Booking("Demo", "A", 10, 1);
        System.out.println("Sebelum ubahLama : lama = " + contoh.getLama());
        ubahLama(contoh, 3);
        System.out.println("Sesudah ubahLama : lama = " + contoh.getLama());
    }

    static void prosesBooking() {
        System.out.println("  Mulai prosesBooking()");
        periksaJam();
        periksaJadwal();
        System.out.println("  Selesai prosesBooking()");
    }

    static void periksaJam() {
        System.out.println("    Mulai periksaJam()");
        System.out.println("    Selesai periksaJam()");
    }

    static void periksaJadwal() {
        System.out.println("    Mulai periksaJadwal()");
        System.out.println("    Selesai periksaJadwal()");
    }

    // parameter jam hanya salinan, jadi perubahan tidak keluar dari method
    static void geserJam(int jam) {
        jam = jam + 5;
        System.out.println("Di dalam geserJam : jam = " + jam);
    }

    // parameter b menunjuk objek yang sama, jadi data aslinya ikut berubah
    static void ubahLama(Booking b, int lamaBaru) {
        b.setLama(lamaBaru);
    }
}

import java.util.Scanner;

// Superclass
class Lapangan {
    private String nama;
    private int harga;

    public Lapangan(String nama, int harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    public int hitungHarga(int lama) {
        return harga * lama;
    }
}

// Subclass Lapangan A (Inheritance)
class LapanganA extends Lapangan {
    public LapanganA() {
        super("A", 100000);
    }

    // Overriding: menghitung harga dengan diskon 10%
    @Override
    public int hitungHarga(int lama) {

        // Pertemuan 7: Call Frames - Simple Variables
        // lama adalah parameter dan total adalah variabel lokal
        int total = getHarga() * lama;

        if (lama >= 3) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
}

// Subclass Lapangan B (Inheritance)
class LapanganB extends Lapangan {
    public LapanganB() {
        super("B", 150000);
    }

    // Overriding: menambahkan biaya lampu
    @Override
    public int hitungHarga(int lama) {
        return getHarga() * lama + 20000;
    }
}

// Class Booking
class Booking {
    private String nama;
    private Lapangan lapangan;
    private int lama;

    public Booking(String nama, Lapangan lapangan, int lama) {
        this.nama = nama;

        // Pertemuan 7: Call Frames - Reference Variables
        // lapangan menerima referensi objek LapanganA atau LapanganB
        this.lapangan = lapangan;

        this.lama = lama;
    }

    public void tampilkanStruk() {
        System.out.println("\n===== STRUK BOOKING =====");
        System.out.println("Nama Pemesan : " + nama);
        System.out.println("Lapangan     : " + lapangan.getNama());
        System.out.println("Lama Sewa    : " + lama + " jam");

        // Pertemuan 10: Polymorphism
        // Method hitungHarga dijalankan sesuai objek lapangan
        System.out.println("Total Bayar  : Rp " + lapangan.hitungHarga(lama));
    }
}

// Main Program
public class Pert10 {
    // Pertemuan 7: Static Variable
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Pertemuan 7: A Typical Calling Sequence
        // main() memanggil method menu()
        menu();
    }

    static void menu() {
        System.out.println("=== BOOKING LAPANGAN FUTSAL ===");
        System.out.println("1. Booking Lapangan A");
        System.out.println("2. Booking Lapangan B");
        System.out.print("Pilih Lapangan: ");

        int pilih = input.nextInt();
        input.nextLine();

        System.out.print("Nama Pemesan: ");
        String nama = input.nextLine();

        System.out.print("Lama Sewa (jam): ");
        int lama = input.nextInt();

        // Pertemuan 7: Call Frames - Reference Variables
        // Variabel lapangan menyimpan referensi objek
        Lapangan lapangan;

        if (pilih == 1) {
            lapangan = new LapanganA();
        } else if (pilih == 2) {
            lapangan = new LapanganB();
        } else {
            System.out.println("Pilihan tidak tersedia.");
            return;
        }

        // Pertemuan 7: Reference Variables
        Booking booking = new Booking(nama, lapangan, lama);

        // Pertemuan 7: A Typical Calling Sequence
        // menu() memanggil tampilkanStruk()
        // tampilkanStruk() memanggil hitungHarga()
        // hitungHarga() menggunakan getHarga()
        booking.tampilkanStruk();
    }
}

package pertemuan10.Projek;

import java.util.Scanner;

// Pertemuan 2: Class, atribut, tipe data, dan variabel
class Lapangan {
    private String nama;
    private int harga;

    // Pertemuan 4: Constructor
    public Lapangan(String nama, int harga) {
        setNama(nama);
        setHarga(harga);
    }

    // Pertemuan 5-6: Getter untuk mengambil nilai atribut private
    public String getNama() {
        return nama;
    }

    public int getHarga() {
        return harga;
    }

    // Pertemuan 5-6: Setter untuk mengubah nilai atribut private
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setHarga(int harga) {
        this.harga = harga;
    }

    // Pertemuan 4: Function dengan parameter dan return
    public int hitungHarga(int lama) {
        return harga * lama;
    }
}

// Pertemuan 8-9: Inheritance (subclass dari Lapangan)
class LapanganA extends Lapangan {
    public LapanganA() {
        super("A", 100000);
    }

    // Pertemuan 10: Polymorphism dengan method overriding
    @Override
    public int hitungHarga(int lama) {
        int total = getHarga() * lama;

        if (lama >= 3) {
            total = total - (total * 10 / 100);
        }

        return total;
    }
}

// Pertemuan 8-9: Inheritance (subclass dari Lapangan)
class LapanganB extends Lapangan {
    public LapanganB() {
        super("B", 150000);
    }

    // Pertemuan 10: Polymorphism dengan method overriding
    @Override
    public int hitungHarga(int lama) {
        return getHarga() * lama + 20000;
    }
}

// Pertemuan 5-6: Encapsulation pada class Booking
class Booking {
    private String nama;
    private Lapangan lapangan;
    private int lama;

    public Booking(String nama, Lapangan lapangan, int lama) {
        setNama(nama);
        setLapangan(lapangan);
        setLama(lama);
    }

    // Pertemuan 5-6: Getter
    public String getNama() {
        return nama;
    }

    public Lapangan getLapangan() {
        return lapangan;
    }

    public int getLama() {
        return lama;
    }

    // Pertemuan 5-6: Setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setLapangan(Lapangan lapangan) {
        this.lapangan = lapangan;
    }

    public void setLama(int lama) {
        this.lama = lama;
    }

    // Pertemuan 4: Method void untuk menampilkan struk
    public void tampilkanStruk() {
        System.out.println("\n===== STRUK BOOKING =====");
        System.out.println("Nama Pemesan : " + getNama());
        System.out.println("Lapangan     : " + lapangan.getNama());
        System.out.println("Lama Sewa    : " + getLama() + " jam");
        System.out.println("Total Bayar  : Rp " + lapangan.hitungHarga(lama));
    }
}

// Main Program
public class Pert10 {

    // Pertemuan 7: Static variable
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        // Pertemuan 7: Pemanggilan static method
        menu();
    }

    // Pertemuan 7: Static method
    // Pertemuan 4: Fungsi rekursif, karena menu() memanggil dirinya sendiri
    static void menu() {
        System.out.println("\n=== BOOKING LAPANGAN FUTSAL ===");
        System.out.println("1. Booking Lapangan A");
        System.out.println("2. Booking Lapangan B");
        System.out.println("0. Keluar");
        System.out.print("Pilih Menu: ");

        int pilih = input.nextInt();
        input.nextLine();

        if (pilih == 0) {
            System.out.println("Program selesai.");
            return;
        }

        if (pilih != 1 && pilih != 2) {
            System.out.println("Pilihan tidak tersedia.");
            menu(); // Rekursif: memanggil menu() kembali
            return;
        }

        System.out.print("Nama Pemesan: ");
        String nama = input.nextLine();

        System.out.print("Lama Sewa (jam): ");
        int lama = input.nextInt();

        // Pertemuan 7: Reference variable
        Lapangan lapangan;

        if (pilih == 1) {
            lapangan = new LapanganA();
        } else {
            lapangan = new LapanganB();
        }

        // Pertemuan 7: Reference variable
        Booking booking = new Booking(nama, lapangan, lama);

        booking.tampilkanStruk();

        // Pertemuan 4: Pemanggilan fungsi rekursif
        menu();
    }
}

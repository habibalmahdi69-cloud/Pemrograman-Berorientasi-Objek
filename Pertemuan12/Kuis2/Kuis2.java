
package Pertemuan12.Kuis2;

import java.util.InputMismatchException;
import java.util.Scanner;

class Kendaraan {

    String jenis;
    int tarif;

    Kendaraan(String jenis, int tarif) {
        this.jenis = jenis;
        this.tarif = tarif;
    }

    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Motor extends Kendaraan {

    Motor() {
        super("Motor", 2000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Mobil extends Kendaraan {

    Mobil() {
        super("Mobil", 5000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}

class Bus extends Kendaraan {

    Bus() {
        super("Bus", 10000);
    }

    @Override
    int hitungBiaya(int jam) {
        return tarif * jam;
    }
}
class StrukParkir {

    static void cetakStruk(Kendaraan kendaraan, int jam, int total) {
        System.out.println("\n===== STRUK PARKIR =====");
        System.out.println("Jenis kendaraan : " + kendaraan.jenis);
        System.out.println("Tarif per jam : Rp" + kendaraan.tarif);
        System.out.println("Lama parkir : " + jam + " jam");
        System.out.println("Total biaya : Rp" + total);
    }
}

public class Kuis2 {

    // Method cetak struk di luar main
   
    

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            try {
                System.out.println("=== PARKIR KENDARAAN ===");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;

                if (pilihan == 1) {
                    kendaraan = new Motor();
                }
                else if (pilihan == 2) {
                    kendaraan = new Mobil();
                }
                else if (pilihan == 3) {
                    kendaraan = new Bus();
                }
                else {
                    throw new IllegalArgumentException(
                        "Pilihan kendaraan tidak tersedia."
                    );
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();

                if (jam <= 0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0."
                    );
                }
                int total = kendaraan.hitungBiaya(jam);
                StrukParkir.cetakStruk(kendaraan, jam, total);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();

            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());

            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }
        }

        input.close();
    }
}

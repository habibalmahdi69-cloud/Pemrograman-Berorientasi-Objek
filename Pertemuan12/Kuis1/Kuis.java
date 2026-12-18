package Pertemuan12.Kuis1;
import java.util.InputMismatchException;
import java.util.Scanner;


class Hewan {
    void suara() {
        System.out.println("Suara hewan");
    }
}
class Kucing extends Hewan {
   @Override
    void suara() {
        System.out.println("Meong meong");
    }
}
class Anjing extends Hewan {

    @Override
    void suara() {
        System.out.println("Guk guk");
    }
}

public class Kuis {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        while (true) {

            Hewan hewan = null;

            System.out.println("\n=== PROGRAM SUARA HEWAN ===");
            System.out.println("1. Kucing");
            System.out.println("2. Anjing");

            try {
                System.out.print("Masukkan pilihan : ");
                int pilihan = input.nextInt();

                if (pilihan == 1) {
                    hewan = new Kucing();
                    System.out.println("Hewan yang dipilih : Kucing");
                }
                else if (pilihan == 2) {
                    hewan = new Anjing();
                    System.out.println("Hewan yang dipilih : Anjing");
                }
                else {
                    System.out.println("Pilihan hewan tidak tersedia.");
                }

                if (hewan != null) {
                    System.out.print("Suara hewan : ");
                    hewan.suara();
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Terjadi kesalahan!");
                System.out.println("Input harus berupa angka.");
                input.nextLine();
            }
        }

        input.close();
    }
}
  
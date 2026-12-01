import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    int tahunTerbit;

    
    Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    void tampilkanInfo() {
        System.out.println("=== DATA BUKU ===");
        System.out.println("Judul        : " + judul);
        System.out.println("Penulis      : " + penulis);
        System.out.println("Tahun Terbit : " + tahunTerbit);
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("--- Input Buku 1 ---");
        System.out.print("Judul        : ");
        String judul1 = input.nextLine();
        System.out.print("Penulis      : ");
        String penulis1 = input.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahun1 = input.nextInt();
        input.nextLine();

        System.out.println("\n--- Input Buku 2 ---");
        System.out.print("Judul        : ");
        String judul2 = input.nextLine();
        System.out.print("Penulis      : ");
        String penulis2 = input.nextLine();
        System.out.print("Tahun Terbit : ");
        int tahun2 = input.nextInt();

        Buku buku1 = new Buku(judul1, penulis1, tahun1);
        Buku buku2 = new Buku(judul2, penulis2, tahun2);

        System.out.println();
        buku1.tampilkanInfo();
        System.out.println();
        buku2.tampilkanInfo();

        input.close();
    }
}
import java.util.Scanner; // Mengimpor kelas Scanner dari pustaka java.util untuk mengambil input dari pengguna

public class BilanganTerbesar {

    public static void main(String[] args) {

        // Membuat objek Scanner bernama 'input' untuk membaca input dari keyboard
        Scanner input = new Scanner(System.in);

        // Meminta pengguna memasukkan bilangan pertama
        System.out.print("Masukkan bilangan pertama: ");
        int bilangan1 = input.nextInt(); // Menyimpan input angka bulat ke variabel bilangan1

        // Meminta pengguna memasukkan bilangan kedua
        System.out.print("Masukkan bilangan kedua: ");
        int bilangan2 = input.nextInt(); // Menyimpan input angka bulat ke variabel bilangan2

        // Percabangan untuk membandingkan kedua bilangan
        if (bilangan1 > bilangan2) {

            // Dieksekusi jika bilangan pertama lebih besar dari bilangan kedua
            System.out.println(
                "Bilangan terbesar adalah " + bilangan1
            );

        } else if (bilangan2 > bilangan1) {

            // Dieksekusi jika bilangan kedua lebih besar dari bilangan pertama
            System.out.println(
                "Bilangan terbesar adalah " + bilangan2
            );

        } else {

            // Dieksekusi jika kedua bilangan bernilai sama (tidak ada yang lebih besar)
            System.out.println("Kedua bilangan sama besar.");

        }

        // Menutup objek Scanner untuk membebaskan sumber daya memori
        input.close();
    }
}

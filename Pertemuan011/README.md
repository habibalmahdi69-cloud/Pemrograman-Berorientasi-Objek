Jawaban Quiz 

Soal 1

Output program:
A
C
D
E

Baris B tidak ikut tercetak karena terjadi exception pada angka 3 Array hanya memiliki indeks 0 sampai 2 sehingga indeks 3 menyebabkan ArrayIndexOutOfBoundsException.

Exception tersebut ditangkap oleh blok catch sehingga program mencetak C. Selanjutnya blok finally tetap dijalankan dan mencetak D. Setelah itu program melanjutkan proses dan mencetak E.

Soal 2

1. ArithmeticException, karena melakukan pembagian bilangan bulat dengan nol.
2. NullPointerException, karena memanggil method length() pada variabel yang bernilai null.
3. NumberFormatException, karena mengubah teks yang bukan angka menjadi integer.
4. ArrayIndexOutOfBoundsException, karena mengakses indeks array yang berada di luar batas.

Soal 3

Terdapat dua kesalahan pada kode awal.

1. Urutan blok catch salah karena catch (Exception e) diletakkan sebelum catch (InputMismatchException e). Perbaikannya adalah meletakkan InputMismatchException terlebih dahulu.
2. Tidak terdapat perintah untuk membersihkan input yang salah. Perbaikannya adalah menambahkan sc.nextLine() di dalam blok catch agar program dapat menerima input berikutnya.
Dengan perbaikan tersebut, program dapat terus meminta input sampai pengguna memasukkan umur berupa angka.

Kode setelah diperbaiki = 

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine();

            } catch (Exception e) {
                System.out.println("Terjadi error lain.");
            }
        }

        sc.close();
    }
}

 Soal 4
  


public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {

        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: "
                + (saldo - jumlah));
    }

    public static void main(String[] args) {

        try {
            tarikSaldo(50000, 100000);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

Hasil output : 
                Error: Saldo tidak mencukupi

Soal 5


Kode program = 


import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.nextLine();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}

Percobaan pertama: Input bukan angka

Masukkan bilangan a: halo
Input harus berupa angka!
--- Proses pengecekan selesai ---

Percobaan kedua: Pembagian dengan nol

Masukkan bilangan a: 10
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---

Percobaan ketiga: Pembagian berhasil

Masukkan bilangan a: 10
Masukkan bilangan b: 2
Hasil pembagian: 5
--- Proses pengecekan selesai ---
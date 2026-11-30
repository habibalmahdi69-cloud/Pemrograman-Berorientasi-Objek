import java.util.Scanner;

public class Projek {
    // Jadwal lapangan A dan B. Tiap array punya 24 kotak (jam 0 sampai 23).
    // Isi 0 = jam kosong, isi 1 = jam sudah dipesan.
    static int[] jadwalA = new int[24];
    static int[] jadwalB = new int[24];

    // Function void: hanya mencetak judul program, tidak mengirim hasil.
    public static void tampilkanHeader() {
        System.out.println("=========================================");
        System.out.println("   SISTEM BOOKING LAPANGAN FUTSAL");
        System.out.println("=========================================");
    }

    // Function void dengan 4 parameter: mencetak struk booking.
    public static void cetakStruk(String nama, String lapangan, int jam, int totalHarga) {
        System.out.println("\nNama Pemesan  : " + nama);
        System.out.println("Tipe Lapangan : " + lapangan);
        System.out.println("Jam Booking   : " + jam + ":00");
        System.out.println("Total Bayar   : Rp " + totalHarga);
    }

    // Function returning value: menghitung harga lalu mengirim hasilnya (int) ke pemanggil.
    public static int hitungTotalHarga(int harga, int jam) {
        return harga * jam;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        tampilkanHeader(); // memanggil function void untuk menampilkan judul

        // Baca teks dulu (nextLine), baru angka (nextInt),
        // supaya sisa Enter tidak membuat input terlewat.
        System.out.print("Nama Pemesan        : ");
        String nama = input.nextLine();
        System.out.print("Pilih Lapangan (A/B): ");
        String lapangan = input.nextLine().toUpperCase(); // diseragamkan jadi huruf besar
        System.out.print("Jam Mulai (0-23)    : ");
        int jam = input.nextInt();
        System.out.print("Lama Sewa (Jam)     : ");
        int lama = input.nextInt();

        // Pilih jadwal: default lapangan A, jika user memilih B maka pakai jadwal B.
        int[] jadwal = jadwalA;
        if (lapangan.equals("B")) jadwal = jadwalB;

        // Validasi: lapangan harus A atau B, jam mulai 0-23, lama lebih dari 0,
        // dan jam selesai (jam + lama) tidak boleh lewat tengah malam (24).
        if ((lapangan.equals("A") || lapangan.equals("B")) &&
            jam >= 0 && jam < 24 && lama > 0 && jam + lama <= 24) {

            // Cek bentrok: anggap tersedia (1), lalu periksa tiap jam yang dipesan.
            // Jika ada satu jam yang sudah terisi, tersedia berubah menjadi 0.
            int tersedia = 1;
            for (int i = jam; i < jam + lama; i++)
                if (jadwal[i] == 1) tersedia = 0;

            if (tersedia == 1) {
                // Tandai semua jam yang dipesan menjadi terisi (1).
                for (int i = jam; i < jam + lama; i++) jadwal[i] = 1;

                // Hitung total dengan function returning value (harga Rp100.000 per jam),
                // lalu kirim hasilnya sebagai argumen ke cetakStruk().
                cetakStruk(nama, "Lapangan " + lapangan, jam,
                           hitungTotalHarga(100000, lama));
            } else System.out.println("Maaf, lapangan penuh pada jam tersebut.");
        } else System.out.println("Input tidak valid!");

        input.close(); // menutup Scanner
    }
}

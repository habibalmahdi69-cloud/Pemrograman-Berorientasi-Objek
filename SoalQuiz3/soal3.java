
import java.util.Scanner;

class Barang {
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

    public Barang(String kode, String nama, double harga, int stok) {
        this.kodeBarang = kode;
        this.namaBarang = nama;
        this.harga = harga;
        this.stok = stok;
    }

    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            stok = stok + jumlah;
            System.out.println("stok berhasil ditambah!");
        } else {
            System.out.println("jumlah tidak valid!");
        }
    }

    public double hitungTotal(int jumlah) {
        double subtotal = harga * jumlah;
        double diskon = 0;

        if (subtotal >= 500000) {
            diskon = subtotal * 0.10;
        }

        return subtotal - diskon;
    }

    public void jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("jumlah tidak valid!");
        } else if (jumlah > stok) {
            System.out.println("stok tidak mencukupi!");
        } else {
            double subtotal = harga * jumlah;
            double total = hitungTotal(jumlah);

            stok = stok - jumlah;

            System.out.println("=== struk pembelian ===");
            System.out.println("barang   : " + namaBarang);
            System.out.println("jumlah   : " + jumlah);
            System.out.println("subtotal : " + subtotal);
            System.out.println("diskon   : " + (subtotal - total));
            System.out.println("total    : " + total);
            System.out.println("sisa stok: " + stok);
        }
    }

    public void tampilkanInfo() {
        System.out.println("kode  : " + kodeBarang);
        System.out.println("nama  : " + namaBarang);
        System.out.println("harga : " + harga);
        System.out.println("stok  : " + stok);
        System.out.println("-----------------------");
    }
}

public class soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Barang[] daftarBarang = new Barang[5];
        int jumlahBarang = 0;
        int pilihan = 0;

        while (pilihan != 5) {
            System.out.println("-- menu penjualan --");
            System.out.println("1. tambah barang");
            System.out.println("2. lihat semua barang");
            System.out.println("3. tambah stok");
            System.out.println("4. beli barang");
            System.out.println("5. keluar");
            System.out.print("pilih menu: ");
            pilihan = input.nextInt();
            input.nextLine();

            if (pilihan == 1) {

                if (jumlahBarang >= 5) {
                    System.out.println("data barang sudah penuh!");
                    System.out.println("maksimal hanya 5 jenis barang.");
                } else {
                    System.out.println("-- tambah barang --");

                    System.out.print("kode barang : ");
                    String kode = input.nextLine();

                    System.out.print("nama barang : ");
                    String nama = input.nextLine();

                    double harga;
                    int stok;

                    do {
                        System.out.print("harga       : ");
                        harga = input.nextDouble();
                    } while (harga <= 0);

                    do {
                        System.out.print("stok awal   : ");
                        stok = input.nextInt();
                    } while (stok < 0);

                    input.nextLine();

                    daftarBarang[jumlahBarang] = new Barang(kode, nama, harga, stok);

                    jumlahBarang++;

                    System.out.println("barang berhasil ditambahkan!");
                    System.out.println("total jenis barang: " + jumlahBarang + "/5");
                }

            } else if (pilihan == 2) {

                if (jumlahBarang == 0) {
                    System.out.println("belum ada barang!");
                } else {
                    System.out.println("-- daftar barang --");

                    for (int i = 0; i < jumlahBarang; i++) {
                        System.out.println("barang ke-" + (i + 1));
                        daftarBarang[i].tampilkanInfo();
                    }
                }

            } else if (pilihan == 3 || pilihan == 4) {

                if (jumlahBarang == 0) {
                    System.out.println("belum ada barang!");
                } else {
                    System.out.println("-- daftar barang --");

                    for (int i = 0; i < jumlahBarang; i++) {
                        System.out.println((i + 1) + ". " + daftarBarang[i].getNamaBarang() + " (Stok: " + daftarBarang[i].getStok() + ")");
                    }

                    System.out.print("pilih nomor barang: ");
                    int nomor = input.nextInt();

                    if (nomor < 1 || nomor > jumlahBarang) {
                        System.out.println("nomor barang tidak valid!");
                    } else {
                        System.out.print("masukkan jumlah: ");
                        int jumlah = input.nextInt();

                        if (pilihan == 3) {
                            daftarBarang[nomor - 1].tambahStok(jumlah);
                        } else {
                            daftarBarang[nomor - 1].jualBarang(jumlah);
                        }
                    }
                }

            } else if (pilihan == 5) {
                System.out.println("program selesai.");

            } else {
                System.out.println("pilihan tidak tersedia!");
            }
        }

        input.close();
    }
}
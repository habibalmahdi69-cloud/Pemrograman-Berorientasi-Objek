import java.util.Scanner;

class Mahasiswa {
    private String nim, nama;
    private int tugas, uts, uas;

    public Mahasiswa(String nim, String nama, int tugas, int uts, int uas) {
        this.nim = nim;
        this.nama = nama;
        setTugas(tugas);
        setUts(uts);
        setUas(uas);
    }

    // Getter
    public String getNim() { return nim; }
    public String getNama() { return nama; }
    public int getTugas() { return tugas; }
    public int getUts() { return uts; }
    public int getUas() { return uas; }

    // Setter: nilai di luar 0-100 ditolak
    private boolean valid(int n) {
        if (n >= 0 && n <= 100) return true;
        System.out.println("[!] Nilai " + n + " tidak valid (0-100), ditolak.");
        return false;
    }
    public void setTugas(int n) { if (valid(n)) tugas = n; }
    public void setUts(int n) { if (valid(n)) uts = n; }
    public void setUas(int n) { if (valid(n)) uas = n; }

    public double hitungNilaiAkhir() {
        return (tugas * 30 + uts * 30 + uas * 40) / 100.0;   // 30%, 30%, 40%
    }

    public String tentukanStatus() {
        return hitungNilaiAkhir() >= 60 ? "LULUS" : "TIDAK LULUS";
    }

    public void tampilkanData() {
        System.out.printf("=== HASIL PENILAIAN MAHASISWA ===%nNIM          : %s%nNama         : %s%n"
            + "Nilai Tugas  : %d%nNilai UTS    : %d%nNilai UAS    : %d%n%nNilai Akhir  : %.2f%nStatus       : %s%n",
            nim, nama, tugas, uts, uas, hitungNilaiAkhir(), tentukanStatus());
    }
}

public class Quiz2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("NIM: ");
        String nim = in.nextLine();
        System.out.print("Nama: ");
        String nama = in.nextLine();
        System.out.print("Nilai Tugas, UTS, UAS: ");
        Mahasiswa m = new Mahasiswa(nim, nama, in.nextInt(), in.nextInt(), in.nextInt());

        System.out.println();
        m.tampilkanData();

        System.out.println("\nUji ubah UTS menjadi 150:");
        m.setUts(150);
        in.close();
    }
}
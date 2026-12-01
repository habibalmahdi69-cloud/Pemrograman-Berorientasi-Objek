

class Employee {
    String nama;
    int gaji;

    void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji: " + gaji);
    }
}

class Manager extends Employee {
    void mengelola() {
        System.out.println("Tugas: Mengelola karyawan");
    }
}

class Programmer extends Employee {
    void coding() {
        System.out.println("Tugas: Membuat program");
    }
}

class Designer extends Employee {
    void mendesain() {
        System.out.println("Tugas: Membuat desain");
    }
}

public class Soal1 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.nama = "Andi";
        m.gaji = 8000000;
        m.tampilkanInfo();
        m.mengelola();

        System.out.println();

        Programmer p = new Programmer();
        p.nama = "Budi";
        p.gaji = 6000000;
        p.tampilkanInfo();
        p.coding();

        System.out.println();

        Designer d = new Designer();
        d.nama = "Citra";
        d.gaji = 5000000;
        d.tampilkanInfo();
        d.mendesain();
    }
}

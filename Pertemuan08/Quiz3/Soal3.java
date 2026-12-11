package Quiz3;
class Person {
    String nama;
    int umur;

    void tampilkanInfo() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

interface Learner {
    void belajar();
}

interface Athlete {
    void berolahraga();
}

class Student extends Person implements Learner, Athlete {
    public void belajar() {
        System.out.println("Aktivitas 1: Belajar di kampus");
    }

    public void berolahraga() {
        System.out.println("Aktivitas 2: Mengikuti UKM olahraga");
    }
}

public class Soal3 {
    public static void main(String[] args) {
        Student s = new Student();
        s.nama = "Habib";
        s.umur = 20;
        s.tampilkanInfo();
        s.belajar();
        s.berolahraga();
    }
}

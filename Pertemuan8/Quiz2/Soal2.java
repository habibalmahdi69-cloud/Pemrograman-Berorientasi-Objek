package Quiz2;
class Fruits {
    String warna;

    void tampilkanWarna() {
        System.out.println("Warna buah: " + warna);
    }
}

class Citrus extends Fruits {
    void jenis() {
        System.out.println("Jenis: Buah sitrus (kaya vitamin C)");
    }
}

class Orange extends Citrus {
    void rasa() {
        System.out.println("Rasa: Manis dan asam");
    }
}

public class Soal2 {
    public static void main(String[] args) {
        Orange o = new Orange();
        o.warna = "Oranye";
        o.tampilkanWarna();
        o.jenis();
        o.rasa();
    }
}

public class App {
    public static void main(String[] args) {
        Manusia m1 = new Manusia("Andi", 30, "Laki-laki", 175, "Indonesia");
        Manusia p1 = new Pelajar("Bryan", 20, "Laki-laki", 170, "Indonesia", "Universitas Sumatera", "Informatika",
                89.5);
        Manusia w1 = new Pekerja("Dina", 28, "Perempuan", 165, "Indonesia", "PT Maju Jaya", "Programmer", 7500000);

        // Polymorphism: objek berbeda memanggil method yang sama tetapi hasilnya
        // berbeda
        System.out.println("=== Perkenalan Manusia ===");
        m1.perkenalan();
        m1.makan();
        m1.tidur();
        m1.tidur(8);

        System.out.println("\n=== Perkenalan Pelajar ===");
        p1.perkenalan();
        p1.makan(); // memanggil versi override dari Pelajar

        System.out.println("\n=== Perkenalan Pekerja ===");
        w1.perkenalan();
        w1.tidur(); // memanggil versi override dari Pekerja

    }
}

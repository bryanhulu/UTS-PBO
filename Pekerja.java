public class Pekerja extends Manusia {
    private String perusahaan;
    private String jabatan;
    private double gaji;

    // Constructor
    public Pekerja(String nama, int umur, String jenisKelamin, double tinggiBadan, String kewarganegaraan,
                   String perusahaan, String jabatan, double gaji) {
        super(nama, umur, jenisKelamin, tinggiBadan, kewarganegaraan);
        this.perusahaan = perusahaan;
        this.jabatan = jabatan;
        this.gaji = gaji;
    }

    // Overriding method dari kelas Manusia
    @Override
    public void tidur() {
        System.out.println(getNama() + " tidur setelah bekerja seharian di " + perusahaan + ".");
    }

    public void bekerja() {
        System.out.println(getNama() + " sedang bekerja sebagai " + jabatan + " di " + perusahaan + ".");
    }

    public void gajian() {
        System.out.println(getNama() + " menerima gaji sebesar Rp " + gaji);
    }

    @Override
    public void perkenalan() {
        super.perkenalan();
        System.out.println("Perusahaan       : " + perusahaan);
        System.out.println("Jabatan          : " + jabatan);
        System.out.println("Gaji             : Rp " + gaji + "\n");
    }
}

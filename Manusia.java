public class Manusia {
    // Properti
    private String nama;
    protected int umur;
    protected String jenisKelamin;
    private double tinggiBadan;
    public String kewarganegaraan;

    // Constructor
    public Manusia(String nama, int umur, String jenisKelamin, double tinggiBadan, String kewarganegaraan) {
        this.nama = nama;
        this.umur = umur;
        this.jenisKelamin = jenisKelamin;
        this.tinggiBadan = tinggiBadan;
        this.kewarganegaraan = kewarganegaraan;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    // Method umum
    public void perkenalan() {
        System.out.println("Nama             : " + nama);
        System.out.println("Umur             : " + umur + " tahun");
        System.out.println("Jenis Kelamin    : " + jenisKelamin);
        System.out.println("Tinggi Badan     : " + tinggiBadan + " cm");
        System.out.println("Kewarganegaraan  : " + kewarganegaraan);
    }

    // Method yang akan dioverride
    public void makan() {
        System.out.println(nama + " sedang makan.");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur.");
    }

    // Overloading: metode dengan nama sama tapi parameter berbeda
    public void tidur(int jamTidur) {
        System.out.println(nama + " tidur selama " + jamTidur + " jam.");
    }
}

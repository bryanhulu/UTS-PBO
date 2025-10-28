public class Pelajar extends Manusia {
    private String universitas;
    private String jurusan;
    private double nilaiAkhir;

    // Constructor
    public Pelajar(String nama, int umur, String jenisKelamin, double tinggiBadan, String kewarganegaraan,
                   String universitas, String jurusan, double nilaiAkhir) {
        super(nama, umur, jenisKelamin, tinggiBadan, kewarganegaraan);
        this.universitas = universitas;
        this.jurusan = jurusan;
        this.nilaiAkhir = nilaiAkhir;
    }

    // Overriding method dari kelas Manusia
    @Override
    public void makan() {
        System.out.println(getNama() + " sedang makan di kantin Universitas " + universitas + ".");
    }

    public void belajar() {
        System.out.println(getNama() + " sedang belajar jurusan " + jurusan + ".");
    }

    public void ujian() {
        System.out.println(getNama() + " sedang ujian. Nilai akhir: " + nilaiAkhir);
    }

    // Menambahkan detail tambahan pada perkenalan (Overriding)
    @Override
    public void perkenalan() {
        super.perkenalan();
        System.out.println("Universitas      : " + universitas);
        System.out.println("Jurusan          : " + jurusan);
        System.out.println("Nilai Akhir      : " + nilaiAkhir + "\n");
    }
}

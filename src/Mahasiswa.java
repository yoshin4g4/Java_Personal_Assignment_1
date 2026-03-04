/**
 * Kelas Mahasiswa merepresentasikan data seorang mahasiswa.
 * Menggunakan prinsip enkapsulasi OOP: atribut private, method public.
 */
public class Mahasiswa {

    // Atribut private agar hanya bisa diakses melalui method
    private String nama;
    private String nim;
    private String jurusan;
    private double ipk;

    /**
     * Constructor untuk menginisialisasi data mahasiswa.
     * @param nama    Nama lengkap mahasiswa
     * @param nim     Nomor Induk Mahasiswa
     * @param jurusan Jurusan mahasiswa
     * @param ipk     Indeks Prestasi Kumulatif
     */
    public Mahasiswa(String nama, String nim, String jurusan, double ipk) {
        this.nama    = nama;
        this.nim     = nim;
        this.jurusan = jurusan;
        this.ipk     = ipk;
    }

    // ===================== GETTER & SETTER =====================

    public String getNama()    { return nama; }
    public String getNim()     { return nim; }
    public String getJurusan() { return jurusan; }
    public double getIpk()     { return ipk; }

    /** Setter IPK digunakan saat update data mahasiswa */
    public void setIpk(double ipk) { this.ipk = ipk; }

    // ===================== METHOD UTAMA =====================

    /**
     * Menampilkan seluruh informasi mahasiswa ke konsol.
     */
    public void tampilkanInfo() {
        System.out.println("Nama    : " + nama);
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
        System.out.printf ("IPK     : %.2f%n", ipk);
    }

    /**
     * Menentukan status kelulusan berdasarkan IPK.
     * @return "Lulus" jika IPK >= 2.00, "Tidak Lulus" jika IPK < 2.00
     */
    public String hitungStatus() {
        if (ipk >= 2.00) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }

    /**
     * Menentukan predikat akademik berdasarkan rentang IPK.
     * Rentang:
     *   3.51 - 4.00 → Dengan Pujian
     *   3.01 - 3.50 → Sangat Memuaskan
     *   2.76 - 3.00 → Memuaskan
     *   2.00 - 2.75 → Cukup
     *   < 2.00      → Tidak Memenuhi Syarat
     * @return String predikat akademik
     */
    public String hitungPredikat() {
        if (ipk >= 3.51) {
            return "Dengan Pujian";
        } else if (ipk >= 3.01) {
            return "Sangat Memuaskan";
        } else if (ipk >= 2.76) {
            return "Memuaskan";
        } else if (ipk >= 2.00) {
            return "Cukup";
        } else {
            return "Tidak Memenuhi Syarat";
        }
    }
}

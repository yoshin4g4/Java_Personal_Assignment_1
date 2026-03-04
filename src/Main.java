import java.util.Scanner;

/**
 * Main class — program utama untuk mengelola data mahasiswa.
 * Menggabungkan Soal 1, Soal 2, dan Soal 3.
 */
public class Main {

    public static void main(String[] args) {

        // ============================================================
        // SOAL 1: Pembuatan Class dan Object (Bobot 30%)
        // Membuat 5 objek mahasiswa dan menyimpannya ke dalam array
        // ============================================================

        // Inisialisasi array dengan 5 slot mahasiswa
        Mahasiswa[] daftar = new Mahasiswa[5];

        // Membuat 5 objek mahasiswa dengan data berbeda
        daftar[0] = new Mahasiswa("Andi Pratama",   "2440001", "Teknik Informatika", 3.75);
        daftar[1] = new Mahasiswa("Budi Santoso",   "2440002", "Sistem Informasi",   3.40);
        daftar[2] = new Mahasiswa("Citra Lestari",  "2440003", "Teknik Informatika", 3.90);
        daftar[3] = new Mahasiswa("Joni Suhartono", "2440004", "Teknik Industri",    3.00);
        daftar[4] = new Mahasiswa("Bulan Suci",     "2440005", "Akuntansi",          3.20);

        // Menampilkan seluruh data mahasiswa menggunakan loop
        System.out.println("=== Data Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println(); // baris kosong pemisah
        }

        // ============================================================
        // SOAL 2: Update IPK dan Status Kelulusan (Bobot 40%)
        // Menggunakan Scanner untuk menerima input dari pengguna
        // ============================================================

        Scanner scanner = new Scanner(System.in);

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = scanner.nextLine().trim();

        // Cari mahasiswa berdasarkan NIM menggunakan loop
        Mahasiswa mahasiswaDitemukan = null;
        for (Mahasiswa m : daftar) {
            if (m.getNim().equals(nimCari)) {
                mahasiswaDitemukan = m;
                break;
            }
        }

        // Proses update jika mahasiswa ditemukan
        if (mahasiswaDitemukan != null) {
            System.out.print("Masukkan IPK baru: ");
            double ipkBaru = scanner.nextDouble();
            mahasiswaDitemukan.setIpk(ipkBaru); // update IPK via setter

            System.out.println("Data berhasil diperbarui!");
            System.out.println();

            // Tampilkan data terbaru beserta status kelulusan
            System.out.println("=== Data Mahasiswa ===");
            mahasiswaDitemukan.tampilkanInfo();
            System.out.println("Status  : " + mahasiswaDitemukan.hitungStatus());
        } else {
            System.out.println("Mahasiswa dengan NIM " + nimCari + " tidak ditemukan.");
        }

        // ============================================================
        // SOAL 3: Menentukan Predikat Akademik (Bobot 30%)
        // Menampilkan predikat seluruh mahasiswa setelah update
        // ============================================================

        System.out.println();
        System.out.println("=== Predikat Akademik Seluruh Mahasiswa ===");
        for (Mahasiswa m : daftar) {
            m.tampilkanInfo();
            System.out.println("Status  : " + m.hitungStatus());
            System.out.println("Predikat: " + m.hitungPredikat());
            System.out.println();
        }

        scanner.close();
    }
}

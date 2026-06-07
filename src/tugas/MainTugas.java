// Nama: Muhammad Satrio Habibi
// NPM : 2410010534

package tugas;

public class MainTugas {
    public static void main(String[] args) {
        String[] mataKuliah = {
            "Pemrograman Berbasis Objek",
            "Struktur Data",
            "Basis Data"
        };

        System.out.println("== Daftar Mata Kuliah ==");
        for (String mk : mataKuliah) {
            System.out.println("- " + mk);
        }

        System.out.println();

        KelasKuliah kelas = new KelasKuliah();

        kelas.tambahMahasiswa(new Mahasiswa("Andi", "2410010001", 85));
        kelas.tambahMahasiswa(new Mahasiswa("Budi", "2410010002", 75));
        kelas.tambahMahasiswa(new Mahasiswa("Citra", "2410010003", 58));
        kelas.tambahMahasiswa(new Mahasiswa("Doni", "2410010004", 90));
        kelas.tambahMahasiswa(new Mahasiswa("Eka", "2410010005", 55));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Rata-rata nilai : " + kelas.hitungRataRata());
        System.out.println("Jumlah lulus    : " + kelas.jumlahLulus());

        System.out.println();
        System.out.println("== Menambahkan Mahasiswa Baru ==");

        kelas.tambahMahasiswa(new Mahasiswa("Muhammad Satrio Habibi", "2410010534", 88));

        kelas.tampilkanSemua();

        System.out.println();
        System.out.println("Jumlah data terbaru: " + kelas.jumlahData());
    }
}
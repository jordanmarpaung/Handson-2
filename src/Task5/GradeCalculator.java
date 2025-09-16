package Task5;

import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== SISTEM PERHITUNGAN NILAI ===");

        // Input data mahasiswa
        System.out.print("Nama Mahasiswa: ");
        String nama = scanner.nextLine();

        System.out.print("Mata Kuliah: ");
        String mataKuliah = scanner.nextLine();

        // Input komponen nilai
        System.out.print("Nilai Tugas (0-100): ");
        double nilaiTugas = scanner.nextDouble();

        System.out.print("Nilai UTS (0-100): ");
        double nilaiUTS = scanner.nextDouble();

        System.out.print("Nilai UAS (0-100): ");
        double nilaiUAS = scanner.nextDouble();

        // Hitung nilai akhir (bobot: Tugas 30%, UTS 30%, UAS 40%)
        double nilaiAkhir = (nilaiTugas * 0.3) + (nilaiUTS * 0.3) + (nilaiUAS * 0.4);

        // Tentukan grade huruf dan konversi skala 4.0
        char gradeHuruf;
        double skala4;
        String keterangan;
        String status;

        if (nilaiAkhir >= 85) {
            gradeHuruf = 'A';
            keterangan = "Sangat Baik";
        } else if (nilaiAkhir >= 70) {
            gradeHuruf = 'B';
            keterangan = "Baik";
        } else if (nilaiAkhir >= 60) {
            gradeHuruf = 'C';
            keterangan = "Cukup";
        } else if (nilaiAkhir >= 50) {
            gradeHuruf = 'D';
            keterangan = "Kurang";
        } else {
            gradeHuruf = 'E';
            keterangan = "Gagal";
        }

        //status kelulusan
        //status= (nilaiAkhir >=60) ?"LULUS : TIDAK LULUS";

        // Output hasil
        System.out.println("\\n=== HASIL PERHITUNGAN NILAI ===");
        System.out.println("Mahasiswa     : " + nama);
        System.out.println("Mata Kuliah   : " + mataKuliah);
        System.out.println("Nilai Tugas   : " + nilaiTugas);
        System.out.println("Nilai UTS     : " + nilaiUTS);
        System.out.println("Nilai UAS     : " + nilaiUAS);
        System.out.println("Nilai Akhir   : " + String.format("%.2f", nilaiAkhir));
        System.out.println("Grade         : " + gradeHuruf);
        System.out.println("Keterangan    : " + keterangan);

        // TODO: Tambahkan fitur:
        // - Validasi input (nilai harus 0-100)
        // - Konversi nilai ke skala 4.0
        // - Status kelulusan (lulus jika >= 60)

        scanner.close();
    }
    private static double inputNilai (Scanner scanner,String label) {
        double nilai;
        while (true) {
            System.out.println(label);

            if (scanner.hasNextDouble()) {
                nilai = scanner.nextDouble();
                scanner.nextLine(); // clear enter

                if (nilai >= 0 && nilai <= 100) {
                    return nilai;
                } else {
                    System.out.println("!!Nilai harus antara 0 sampai 100.Silahkan coba lagi.");
                }

            }else {
                System.out.println("!!input tidak valid! Masukkan angka saja.");
            }
        }
    }
}


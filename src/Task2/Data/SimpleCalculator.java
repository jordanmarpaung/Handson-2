package Task2.Data;

import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== KALKULATOR SEDERHANA ===");

        // Input dua angka
        System.out.print("Masukkan angka pertama: ");
        double angka1 = scanner.nextDouble();

        System.out.print("Masukkan angka kedua: ");
        double angka2 = scanner.nextDouble();

        // Hitung dan tampilkan hasil operasi matematika
        double hasil  = angka1 + angka2;
        double hasil2 = angka1 - angka2;
        double hasil3 = angka1 * angka2;
        double hasil4 = angka1 / angka2;
        double hasil5 = angka1 % angka2;

        // Tampilkan hasil dengan format yang rapi
        System.out.println("\\n=== HASIL PERHITUNGAN ===");
        System.out.println("Hasil Penjumalahan : " + hasil);
        System.out.println("Hasil Pengurangan : " + hasil2);
        System.out.println("Hasil Perkaliann : " + hasil3);
        System.out.println("Hasil Pembagiann : " + hasil4);
        System.out.println("Hasil Hasil Sisa Bagi : " + hasil5);

        scanner.close();
    }
}


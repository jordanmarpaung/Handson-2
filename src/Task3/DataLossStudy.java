package Task3;

public class DataLossStudy {
    public static void main(String[] args) {
        System.out.println("=== STUDI KASUS DATA LOSS ===");

        // Kasus 1: Sistem Penilaian
        System.out.println("1. Sistem Penilaian:");
        double nilaiAsli = 87.65;
        int nilaiHuruf = (int) nilaiAsli; // Data loss!

        System.out.println("Nilai asli: " + nilaiAsli);
        System.out.println("Nilai setelah casting ke int: " + nilaiHuruf);
        System.out.println("Data yang hilang: " + (nilaiAsli - nilaiHuruf));

        // Kasus 2: Populasi Negara
        System.out.println("\n2. Data Populasi:");
        long populasiIndonesia = 273_523_615L; // 273 juta+
        int populasiInt = (int) populasiIndonesia; // Overflow!

        System.out.println("Populasi asli (long): " + populasiIndonesia);
        System.out.println("Populasi setelah casting ke int: " + populasiInt);

        // TODO: Buat 3 skenario lagi yang mendemonstrasikan data loss:

        // 3. Konversi mata uang (rupiah ke dollar dengan presisi)
        System.out.println("\n3.Konversi Mata Uang:");
        int rupiah =750_000_000;
        double dollar = (double) rupiah/205_000_00;
        int dollarInt =(int) dollar;

        System.out.println("Rupiah :" + rupiah);
        System.out.println("Dollar (presisi) : " + dollar);
        System.out.println("Dollar (dibulatkan): " + dollarInt);
        System.out.println("// Dampak : kehilangan nilai pecahan dollar! ");

        // 4. Pengukuran jarak GPS
        System.out.println("\n4. Jarak GPS:");
        double jarak = 355_786_098;
        float jarakPendek = (float) jarak;

        System.out.println("Asli (double):" + jarak);
        System.out.println("Setelah casting (float):" + jarakPendek);

        // 5.Perhitungan waktu dengan milidetik
        System.out.println("\n5.Waktu (ms):");
        long waktu = 6_000_000_000L;
        int waktuInt =(int) waktu;

        System.out.println("Asli(long): " + waktu );
        System.out.println("Setelah casting (int): " + waktuInt);
    }
}

